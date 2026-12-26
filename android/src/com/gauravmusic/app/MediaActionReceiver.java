package com.gauravmusic.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * Dispatches notification media control button taps back into MainActivity's WebView.
 */
public class MediaActionReceiver extends BroadcastReceiver {
    public static final String ACTION_PREV = "com.gauravmusic.app.ACTION_PREV";
    public static final String ACTION_TOGGLE = "com.gauravmusic.app.ACTION_TOGGLE";
    public static final String ACTION_NEXT = "com.gauravmusic.app.ACTION_NEXT";
    public static final String ACTION_STOP = "com.gauravmusic.app.ACTION_STOP";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) return;
        String action = intent.getAction();
        String cmd = null;
        if (ACTION_PREV.equals(action)) cmd = "prev";
        else if (ACTION_TOGGLE.equals(action)) cmd = "toggle";
        else if (ACTION_NEXT.equals(action)) cmd = "next";
        else if (ACTION_STOP.equals(action)) cmd = "stop";

        if (cmd == null) return;

        if (ACTION_STOP.equals(action)) {
            MainActivity.dispatchMediaCommand("stop");
            Intent stopIntent = new Intent(context, MusicService.class);
            context.stopService(stopIntent);
        } else {
            MainActivity.dispatchMediaCommand(cmd);
        }
    }
}
