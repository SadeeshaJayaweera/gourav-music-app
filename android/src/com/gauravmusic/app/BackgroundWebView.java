package com.gauravmusic.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;

/**
 * Custom WebView that keeps Chromium media playback and JavaScript timers active
 * even when the user presses Home or locks the phone screen.
 */
public class BackgroundWebView extends WebView {

    private volatile boolean keepPlaybackAlive = false;

    public BackgroundWebView(Context context) {
        super(context);
    }

    public BackgroundWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setKeepPlaybackAlive(boolean active) {
        this.keepPlaybackAlive = active;
    }

    public boolean isKeepPlaybackAlive() {
        return keepPlaybackAlive;
    }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        if (keepPlaybackAlive && visibility != View.VISIBLE) {
            // Trick Chromium into keeping YouTube IFrame audio alive in background & locked screen
            super.onWindowVisibilityChanged(View.VISIBLE);
            return;
        }
        super.onWindowVisibilityChanged(visibility);
    }
}
