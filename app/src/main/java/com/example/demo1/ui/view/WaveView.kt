package com.example.demo1.ui.view.custom

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import android.view.animation.LinearInterpolator
import androidx.core.content.ContextCompat
import com.example.demo1.R
import java.util.*
import kotlin.math.min

class WaveView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        isAntiAlias = true
    }

    private val path = Path()
    private val wavePath = Path()

    // Wave properties
    private var waveAmplitude = 50f
    private var waveSpeed = 0.02f
    private var waveLength = 400f
    private var waveColor = ContextCompat.getColor(context, R.color.wave_color)

    private var offset = 0f
    private val timer = Timer()
    private var isAnimating = false

    init {
        paint.color = waveColor
        startAnimation()
    }

    fun startAnimation() {
        if (isAnimating) return

        isAnimating = true
        timer.scheduleAtFixedRate(object : TimerTask() {
            override fun run() {
                offset += waveSpeed
                if (offset > waveLength) offset = 0f
                postInvalidate()
            }
        }, 0, 16) // ~60 FPS
    }

    fun stopAnimation() {
        isAnimating = false
        timer.cancel()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()

        // Draw wave background
        paint.color = waveColor

        wavePath.reset()
        wavePath.moveTo(0f, height / 2)

        // Create wave pattern
        val segments = (width / waveLength).toInt() + 2

        for (i in 0..segments) {
            val x = i * waveLength - offset
            val y = if (i % 2 == 0) height / 2 - waveAmplitude else height / 2 + waveAmplitude
            wavePath.quadTo(x, y, x + waveLength / 2, height / 2)
        }

        // Close the path to fill the area below
        wavePath.lineTo(width, height)
        wavePath.lineTo(0f, height)
        wavePath.close()

        canvas.drawPath(wavePath, paint)
    }

    fun setWaveColor(color: Int) {
        waveColor = color
        paint.color = color
        invalidate()
    }

    fun setWaveAmplitude(amplitude: Float) {
        waveAmplitude = amplitude
        invalidate()
    }

    fun setWaveSpeed(speed: Float) {
        waveSpeed = speed
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        stopAnimation()
    }
}

/*
import 'package:flutter/material.dart';
import 'package:md_08_flutter_fpoly_cinemanow_fe/src/constant/app_colors.dart';

/// 🌊 **Step 1: Tạo StatefulWidget chứa hiệu ứng sóng nước**
/// - Sử dụng `AnimatedBuilder` để cập nhật UI liên tục.
/// - `AnimationController` giúp tạo hiệu ứng lặp lại.
/// - Dùng `CustomPaint` để vẽ hình sóng.
class WaveBackground extends StatefulWidget {
  final bool isDarkMode; // ✅ Thêm trạng thái sáng/tối

  const WaveBackground({Key? key, required this.isDarkMode}) : super(key: key);

  @override
  State<WaveBackground> createState() => _WaveBackgroundState();
}

class _WaveBackgroundState extends State<WaveBackground> with TickerProviderStateMixin {
  late AnimationController _controller;

  /// 🏁 **Step 2: Khởi tạo AnimationController**
  /// - Điều chỉnh tốc độ animation với `duration`.
  /// - Lặp lại animation vô hạn với `repeat()`.
  @override
  void initState() {
    super.initState();
    _controller = AnimationController(
      duration: const Duration(milliseconds: 3000), // Tốc độ chuyển động sóng
      vsync: this,
    );
    _controller.repeat(); // Lặp lại sóng liên tục
  }

  /// 📌 **Step 3: Giải phóng bộ nhớ khi widget bị hủy**
  @override
  void dispose() {
    _controller.dispose();
    super.dispose();
  }

  /// 🎨 **Step 4: Vẽ animation với CustomPaint**
  Widget _buildAnimation(BuildContext context, Widget? widget) {
    return SizedBox(
      width: MediaQuery.of(context).size.width,
      height: MediaQuery.of(context).size.height,
      child: CustomPaint(
        painter: WavePainter(
          controller: _controller,
          waves: 2,           // Số lượng sóng
          waveAmplitude: 10,  // Độ cao của sóng
          isDarkMode: this.widget.isDarkMode, // ✅ Truyền trạng thái sáng/tối vào Painter
        ),
      ),
    );
  }

  /// 🏗 **Step 5: Sử dụng AnimatedBuilder để cập nhật UI**
  @override
  Widget build(BuildContext context) {
    return AnimatedBuilder(
      animation: _controller,
      builder: _buildAnimation,
    );
  }
}

/// 🎨 **Step 6: CustomPainter vẽ hiệu ứng sóng**
/// - Vẽ sóng bằng `quadraticBezierTo()`.
/// - Tạo hiệu ứng di chuyển bằng `AnimationController`.
class WavePainter extends CustomPainter {
  late final Animation<double> position;
  final Animation<double> controller;
  final bool isDarkMode; // ✅ Thêm trạng thái sáng/tối

  /// 🏗 **Step 7: Cấu hình các tham số vẽ sóng**
  final int waves;          // Số lượng sóng
  final double waveAmplitude; // Độ cao của sóng
  int get waveSegments => 2 * waves - 1; // Chia sóng thành các đoạn nhỏ

  /// 🛠 **Step 8: Khởi tạo animation di chuyển**
  /// - Sử dụng `Tween` để tạo hiệu ứng sóng trôi.
  WavePainter({required this.controller, required this.waves, required this.waveAmplitude, required this.isDarkMode}) {
    position = Tween(begin: 0.0, end: 1.0)
        .chain(CurveTween(curve: Curves.linear))
        .animate(controller);
  }

  /// ✏️ **Step 9: Vẽ đường sóng nước**
  /// - Sử dụng `quadraticBezierTo` để tạo sóng cong.
  void drawWave(Path path, int wave, size) {
    double waveWidth = size.width / waveSegments; // Độ rộng của một sóng đơn lẻ
    double waveMinHeight = size.height / 2; // Độ cao trung bình của sóng

    double x1 = wave * waveWidth + waveWidth / 2;
    double y1 = waveMinHeight + (wave.isOdd ? waveAmplitude : -waveAmplitude);

    double x2 = x1 + waveWidth / 2;
    double y2 = waveMinHeight;

    // Vẽ đường cong từ điểm này sang điểm tiếp theo
    path.quadraticBezierTo(x1, y1, x2, y2);

    if (wave <= waveSegments) {
      drawWave(path, wave + 1, size); // Đệ quy để tiếp tục vẽ
    }
  }

  /// 🖌 **Step 10: Vẽ sóng nước lên canvas**
  @override
  void paint(Canvas canvas, Size size) {
    Paint paint = Paint()
      ..color = isDarkMode
          ? AppColorsDark.buttonNoSel.withOpacity(0.5) // ✅ Màu sóng Dark Mode
          : AppColorsLight.buttonNoSel.withOpacity(0.5) // ✅ Màu sóng Light Mode
      ..style = PaintingStyle.fill;

    // 🎨 **Step 10.1: Vẽ đường cong sóng**
    Path path = Path()
      ..moveTo(0, size.height / 2);
    drawWave(path, 0, size);

    // 🎨 **Step 10.2: Đóng khung sóng xuống phía dưới màn hình**
    double waveWidth = (size.width / waveSegments) * 2;

    // 🎯 **Sửa đường viền để che phủ toàn bộ phần dưới**
    path
      ..lineTo(size.width + waveWidth, size.height)
      ..lineTo(size.width + waveWidth, 0) // Đưa sóng lên sát viền trên
      ..lineTo(0, 0) // Đóng vùng phía trên để không bị hở
      ..close();

    Path shiftedPath = path.shift(Offset(-position.value * waveWidth, 0));

    canvas.drawPath(shiftedPath, paint);
  }

  /// 🔄 **Step 11: Kiểm tra khi nào cần vẽ lại**
  @override
  bool shouldRepaint(CustomPainter oldDelegate) => true;
}

 */