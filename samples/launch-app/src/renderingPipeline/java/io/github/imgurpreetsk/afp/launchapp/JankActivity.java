package io.github.imgurpreetsk.afp.launchapp;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

// The rendering-pipeline chapter counts the jank frames of this Activity with dumpsys gfxinfo.
public class JankActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MovingCircleView circle = new MovingCircleView(this);
        Button jank = new Button(this);
        jank.setText("Jank");
        jank.setOnClickListener(view -> circle.slowFrames = 5);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.addView(jank);
        root.addView(circle, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
        setContentView(root);

        // Each update calls invalidate(), so the UI thread records the view again in each frame.
        ValueAnimator animator = ValueAnimator.ofFloat(0f, 1f);
        animator.setDuration(2_000);
        animator.setRepeatCount(ValueAnimator.INFINITE);
        animator.setRepeatMode(ValueAnimator.REVERSE);
        animator.addUpdateListener(animation -> {
            circle.position = (float) animation.getAnimatedValue();
            circle.invalidate();
        });
        animator.start();
    }

    static class MovingCircleView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        float position;
        // The count of the next onDraw calls that sleep.
        int slowFrames;

        MovingCircleView(Context context) {
            super(context);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            if (slowFrames > 0) {
                slowFrames--;
                // The sleep adds 100 ms to the UI thread part of this frame.
                SystemClock.sleep(100);
            }
            float radius = getWidth() / 10f;
            float x = radius + position * (getWidth() - 2 * radius);
            canvas.drawCircle(x, getHeight() / 2f, radius, paint);
        }
    }
}
