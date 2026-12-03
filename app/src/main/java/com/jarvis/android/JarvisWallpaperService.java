package com.jarvis.android;

import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Color;

public class JarvisWallpaperService extends WallpaperService {

    @Override
    public Engine onCreateEngine() {
        return new JarvisEngine();
    }

    private class JarvisEngine extends Engine {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        @Override
        public void onSurfaceChanged(SurfaceHolder holder,
                int format, int width, int height) {
            super.onSurfaceChanged(holder, format, width, height);
            drawWallpaper(holder, width, height);
        }

        private void drawWallpaper(SurfaceHolder holder,
                int width, int height) {
            Canvas canvas = null;
            try {
                canvas = holder.lockCanvas();
                if (canvas != null) {
                    canvas.drawColor(Color.rgb(2, 10, 25));

                    paint.setColor(Color.CYAN);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(3);

                    float cx = width / 2f;
                    float cy = height / 2f;

                    canvas.drawCircle(cx, cy, 100, paint);
                    canvas.drawCircle(cx, cy, 115, paint);

                    paint.setStyle(Paint.Style.FILL);
                    paint.setTextSize(42);
                    canvas.drawText("J.A.R.V.I.S",
                            cx - 110, cy + 170, paint);
                }
            } finally {
                if (canvas != null) {
                    holder.unlockCanvasAndPost(canvas);
                }
            }
        }

        @Override
        public void onVisibilityChanged(boolean visible) {
            if (visible) {
                SurfaceHolder holder = getSurfaceHolder();
                drawWallpaper(holder, 1080, 2400);
            }
        }
    }
}
