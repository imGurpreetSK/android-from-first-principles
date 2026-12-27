package io.github.imgurpreetsk.afp.launchapp;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

// The touch-dispatch chapter logs the touch calls of this Activity, of its parent view and of the child view.
public class TouchDispatchActivity extends Activity {
    static final String TAG = "TouchDispatch";

    static void log(String call, MotionEvent ev) {
        Log.d(TAG, call + " " + MotionEvent.actionToString(ev.getActionMasked()));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LogParent parent = new LogParent(this);
        parent.addView(new LogChild(this), new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        setContentView(parent);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        log("Activity.dispatchTouchEvent", ev);
        return super.dispatchTouchEvent(ev);
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        log("Activity.onTouchEvent", ev);
        return super.onTouchEvent(ev);
    }

    // A ViewGroup that takes the gesture after a vertical move larger than the touch slop, as a vertical scroll view does.
    static class LogParent extends FrameLayout {
        private final int touchSlop;
        private float downY;

        LogParent(Context context) {
            super(context);
            touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        }

        @Override
        public boolean dispatchTouchEvent(MotionEvent ev) {
            log("parent.dispatchTouchEvent", ev);
            return super.dispatchTouchEvent(ev);
        }

        @Override
        public boolean onInterceptTouchEvent(MotionEvent ev) {
            if (ev.getActionMasked() == MotionEvent.ACTION_DOWN) {
                downY = ev.getY();
            }
            boolean intercept = ev.getActionMasked() == MotionEvent.ACTION_MOVE
                    && Math.abs(ev.getY() - downY) > touchSlop;
            Log.d(TAG, "parent.onInterceptTouchEvent "
                    + MotionEvent.actionToString(ev.getActionMasked()) + " returns " + intercept);
            return intercept;
        }

        @Override
        public boolean onTouchEvent(MotionEvent ev) {
            log("parent.onTouchEvent", ev);
            return true;
        }
    }

    // A view that takes each event. It returns true for ACTION_DOWN, so it becomes the touch target of the parent.
    static class LogChild extends View {
        LogChild(Context context) {
            super(context);
        }

        @Override
        public boolean dispatchTouchEvent(MotionEvent ev) {
            log("child.dispatchTouchEvent", ev);
            return super.dispatchTouchEvent(ev);
        }

        @Override
        public boolean onTouchEvent(MotionEvent ev) {
            log("child.onTouchEvent", ev);
            return true;
        }
    }
}
