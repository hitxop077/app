package p416ng;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p261ig.Gyx10a;
import p261ig.NUIvmoc;
import p261ig.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AAnYcst extends Dialog {
    public static AAnYcst vskcqLTQ;
    public TextView fdmP9GD;
    public TextView gmzPK;
    public Button njNibPNp;
    public TextView vo5p9AUA;
    public WeakReference xINpNt2d;
    public TextView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ View.OnClickListener gmzPK;
        public final /* synthetic */ WeakReference njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(WeakReference weakReference, String str, View.OnClickListener onClickListener) {
            this.njNibPNp = weakReference;
            this.vo5p9AUA = str;
            this.gmzPK = onClickListener;
        }

        public static /* synthetic */ void eszJ2B0a(View.OnClickListener onClickListener, View view) {
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            AAnYcst.vskcqLTQ.dismiss();
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst.vskcqLTQ = AAnYcst.zDWsfFRp((Context) this.njNibPNp.get());
            AAnYcst.vskcqLTQ.setTitle((CharSequence) null);
            AAnYcst.vskcqLTQ.dUI84(this.vo5p9AUA);
            AAnYcst.vskcqLTQ.setCancelable(false);
            AAnYcst aAnYcst = AAnYcst.vskcqLTQ;
            String string = ((Context) this.njNibPNp.get()).getString(NUIvmoc.f3836ok);
            final View.OnClickListener onClickListener = this.gmzPK;
            aAnYcst.osx7Pl0E(-1, string, new View.OnClickListener() { // from class: ng.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AAnYcst.MY3jR.eszJ2B0a(onClickListener, view);
                }
            });
            AAnYcst.vskcqLTQ.show();
        }
    }

    public AAnYcst(Context context) {
        super(context, R.style.Theme.Holo.Dialog.MinWidth);
        vskcqLTQ = this;
        this.xINpNt2d = new WeakReference(context);
        getWindow().requestFeature(1);
        setContentView(Gyx10a.auth_custom_dialog);
        ivfTYNl();
    }

    public static void eLbhX59K() {
        AAnYcst aAnYcst = vskcqLTQ;
        if (aAnYcst == null || !aAnYcst.isShowing() || vskcqLTQ.getWindow() == null || !vskcqLTQ.getWindow().isActive()) {
            return;
        }
        vskcqLTQ.dismiss();
    }

    public static void rjljd6i(Context context, String str, View.OnClickListener onClickListener) {
        WeakReference weakReference = new WeakReference(context);
        if (!(weakReference.get() instanceof Activity) || ((Activity) weakReference.get()).isFinishing() || ((Activity) weakReference.get()).isDestroyed()) {
            return;
        }
        AAnYcst aAnYcst = vskcqLTQ;
        if (aAnYcst != null && aAnYcst.isShowing() && vskcqLTQ.getWindow() != null && vskcqLTQ.getWindow().isActive()) {
            vskcqLTQ.dismiss();
        }
        ((Activity) weakReference.get()).runOnUiThread(new MY3jR(weakReference, str, onClickListener));
    }

    public static AAnYcst zDWsfFRp(Context context) {
        WeakReference weakReference = new WeakReference(context);
        AAnYcst aAnYcst = vskcqLTQ;
        if (aAnYcst != null && aAnYcst.isShowing() && vskcqLTQ.getWindow() != null && vskcqLTQ.getWindow().isActive()) {
            vskcqLTQ.dismiss();
        }
        if ((weakReference.get() instanceof Activity) && !((Activity) weakReference.get()).isFinishing() && !((Activity) weakReference.get()).isDestroyed()) {
            vskcqLTQ = new AAnYcst((Context) weakReference.get());
        }
        return vskcqLTQ;
    }

    public void dUI84(CharSequence charSequence) {
        this.zYD7SXW6.setText(charSequence);
    }

    public final void ivfTYNl() {
        this.njNibPNp = (Button) findViewById(VI3TfJlk.w_custom_dialog_btn_positive);
        this.vo5p9AUA = (TextView) findViewById(VI3TfJlk.w_custom_dialog_btn_negative);
        this.gmzPK = (TextView) findViewById(VI3TfJlk.w_custom_dialog_title);
        this.fdmP9GD = (TextView) findViewById(VI3TfJlk.w_custom_dialog_title_with_drawable);
        this.zYD7SXW6 = (TextView) findViewById(VI3TfJlk.w_custom_dialog_message);
    }

    public void oZ7qYn(CharSequence charSequence) {
        this.fdmP9GD.setVisibility(0);
        this.gmzPK.setVisibility(8);
        if (TextUtils.isEmpty(charSequence)) {
            this.fdmP9GD.setText(((Context) this.xINpNt2d.get()).getString(NUIvmoc.alert));
        } else {
            this.fdmP9GD.setText(charSequence);
        }
    }

    public void osx7Pl0E(int i10, CharSequence charSequence, View.OnClickListener onClickListener) {
        if (i10 == -1) {
            this.njNibPNp.setText(charSequence);
            this.njNibPNp.setOnClickListener(onClickListener);
        } else if (i10 == -2) {
            this.vo5p9AUA.setVisibility(0);
            this.vo5p9AUA.setText(charSequence);
            this.vo5p9AUA.setOnClickListener(onClickListener);
        } else if (i10 == -3) {
            this.vo5p9AUA.setVisibility(8);
            this.njNibPNp.setText(charSequence);
            this.njNibPNp.setOnClickListener(onClickListener);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        this.fdmP9GD.setVisibility(8);
        this.gmzPK.setVisibility(0);
        if (TextUtils.isEmpty(charSequence)) {
            this.gmzPK.setText(((Context) this.xINpNt2d.get()).getString(NUIvmoc.alert));
        } else {
            this.gmzPK.setText(charSequence);
        }
    }
}
