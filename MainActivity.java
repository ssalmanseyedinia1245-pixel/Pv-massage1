package app.pvmassage;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.graphics.Color;

public final class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        page.setBackgroundColor(Color.rgb(244, 246, 254));
        page.setPaddingRelative(dp(24), dp(28), dp(24), dp(24));
        page.setOnApplyWindowInsetsListener((view, insets) -> {
            page.setPaddingRelative(dp(24), dp(28) + insets.getSystemWindowInsetTop(),
                dp(24), dp(24) + insets.getSystemWindowInsetBottom());
            return insets;
        });
        setContentView(page);

        TextView title = new TextView(this);
        title.setText("pv massage");
        title.setTextDirection(View.TEXT_DIRECTION_LTR);
        title.setGravity(Gravity.RIGHT);
        title.setTextColor(Color.rgb(26, 41, 106));
        title.setTextSize(34);
        page.addView(title);

        TextView status = new TextView(this);
        status.setText("پیش‌نمایش اندروید\nآزمایش نصب، نمایش فارسی و جلوگیری از اسکرین‌شات");
        status.setTextColor(Color.rgb(55, 65, 101));
        status.setTextSize(17);
        status.setPadding(0, dp(18), 0, dp(18));
        page.addView(status);

        Button privacy = new Button(this);
        privacy.setText("سپر امنیتی");
        privacy.setOnClickListener(view -> new AlertDialog.Builder(this)
            .setTitle("سپر امنیتی")
            .setMessage("این پیش‌نمایش مجوزی درخواست نمی‌کند. ثبت آیدی و ارسال پیام و ویس هنوز فعال نیست.")
            .setPositiveButton("باشه", null)
            .show());
        page.addView(privacy);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
