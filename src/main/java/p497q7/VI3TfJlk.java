package p497q7;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VI3TfJlk extends androidx.appcompat.app.VI3TfJlk {
    public Context fdmP9GD;
    public TextView gmzPK;
    public Button njNibPNp;
    public TextView vo5p9AUA;
    public CheckBox xINpNt2d;
    public TextView zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.fdmP9GD = context;
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        setContentView(B7egvu.dialog_custom_wallet_alert);
        ivfTYNl();
    }

    private final void ivfTYNl() {
        this.njNibPNp = (Button) findViewById(DrXCNOo9.w_custom_dialog_btn_positive);
        this.vo5p9AUA = (TextView) findViewById(DrXCNOo9.w_custom_dialog_btn_negative);
        this.gmzPK = (TextView) findViewById(DrXCNOo9.w_custom_dialog_title);
        this.zYD7SXW6 = (TextView) findViewById(DrXCNOo9.w_custom_dialog_message);
        this.xINpNt2d = (CheckBox) findViewById(DrXCNOo9.w_custom_checkbox);
    }

    public final void osx7Pl0E(String title, String message, String cta, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TextView textView = this.gmzPK;
        if (textView != null) {
            textView.setText(title);
        }
        TextView textView2 = this.zYD7SXW6;
        if (textView2 != null) {
            textView2.setText(message);
        }
        Button button = this.njNibPNp;
        if (button != null) {
            button.setText(cta);
        }
        Button button2 = this.njNibPNp;
        if (button2 != null) {
            button2.setOnClickListener(listener);
        }
        TextView textView3 = this.vo5p9AUA;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
    }
}
