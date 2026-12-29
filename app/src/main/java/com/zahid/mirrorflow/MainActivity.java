package com.zahid.mirrorflow;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.google.android.gms.cast.framework.CastButtonFactory;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.SessionManagerListener;

public class MainActivity extends Activity {
    private TextView status;
    private CastContext castContext;

    private final SessionManagerListener<CastSession> sessionListener =
            new SessionManagerListener<CastSession>() {
        @Override public void onSessionStarting(CastSession session) { }
        @Override public void onSessionStarted(CastSession session, String sessionId) { updateStatus(); }
        @Override public void onSessionStartFailed(CastSession session, int error) { updateStatus(); }
        @Override public void onSessionEnding(CastSession session) { }
        @Override public void onSessionEnded(CastSession session, int error) { updateStatus(); }
        @Override public void onSessionResuming(CastSession session, String sessionId) { }
        @Override public void onSessionResumed(CastSession session, boolean wasSuspended) { updateStatus(); }
        @Override public void onSessionResumeFailed(CastSession session, int error) { updateStatus(); }
        @Override public void onSessionSuspended(CastSession session, int reason) { updateStatus(); }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(7, 9, 22));
        getWindow().setNavigationBarColor(Color.rgb(7, 9, 22));
        buildDashboard();

        try {
            castContext = CastContext.getSharedInstance(this);
            castContext.getSessionManager().addSessionManagerListener(sessionListener, CastSession.class);
            updateStatus();
        } catch (Exception exception) {
            status.setText("Google Cast is unavailable on this phone.");
        }
    }

    private void buildDashboard() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 32, 28, 32);
        root.setBackgroundColor(Color.rgb(7, 9, 22));

        TextView title = new TextView(this);
        title.setText("MIRRORFLOW");
        title.setTextColor(Color.rgb(0, 229, 255));
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        title.setLetterSpacing(0.12f);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your screen. Your big screen.");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(17);
        subtitle.setGravity(Gravity.CENTER);
        addWithTopMargin(root, subtitle, 14);

        status = new TextView(this);
        status.setText("Preparing Google Cast…");
        status.setTextColor(Color.rgb(195, 205, 230));
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);
        addWithTopMargin(root, status, 34);

        TextView instructions = new TextView(this);
        instructions.setText("Tap the Cast icon in the top-right menu to find compatible TVs.\n\nPhone and TV must use the same Wi-Fi network.");
        instructions.setTextColor(Color.rgb(155, 168, 198));
        instructions.setTextSize(14);
        instructions.setGravity(Gravity.CENTER);
        addWithTopMargin(root, instructions, 24);

        TextView credit = new TextView(this);
        credit.setText("Made by Zahid");
        credit.setTextColor(Color.rgb(175, 105, 255));
        credit.setTextSize(13);
        addWithTopMargin(root, credit, 52);
        setContentView(root);
    }

    private void addWithTopMargin(LinearLayout parent, TextView view, int topDp) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = (int) (topDp * getResources().getDisplayMetrics().density);
        parent.addView(view, params);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem castItem = menu.add(Menu.NONE, 1001, Menu.NONE, "Cast");
        castItem.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        CastButtonFactory.setUpMediaRouteButton(getApplicationContext(), menu, 1001);
        return true;
    }

    private void updateStatus() {
        if (status == null) return;
        if (castContext != null) {
            CastSession session = castContext.getSessionManager().getCurrentCastSession();
            if (session != null && session.isConnected() && session.getCastDevice() != null) {
                status.setText("Connected to " + session.getCastDevice().getFriendlyName());
                return;
            }
        }
        status.setText("No TV connected. Tap Cast to search.");
    }

    @Override
    protected void onDestroy() {
        if (castContext != null) {
            castContext.getSessionManager().removeSessionManagerListener(sessionListener, CastSession.class);
        }
        super.onDestroy();
    }
}
