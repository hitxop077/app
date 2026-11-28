package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends VI3TfJlk implements DialogInterface {
    public final AlertController njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final int aXYSYCVY;
        public final AlertController.AAnYcst eszJ2B0a;

        public MY3jR(Context context) {
            this(context, AAnYcst.dUI84(context, 0));
        }

        public MY3jR aXYSYCVY(boolean z10) {
            this.eszJ2B0a.jAM6dcNA = z10;
            return this;
        }

        public AAnYcst create() {
            AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a.eszJ2B0a, this.aXYSYCVY);
            this.eszJ2B0a.eszJ2B0a(aAnYcst.njNibPNp);
            aAnYcst.setCancelable(this.eszJ2B0a.jAM6dcNA);
            if (this.eszJ2B0a.jAM6dcNA) {
                aAnYcst.setCanceledOnTouchOutside(true);
            }
            aAnYcst.setOnCancelListener(this.eszJ2B0a.rtsRj);
            aAnYcst.setOnDismissListener(this.eszJ2B0a.oyaOvpOs);
            DialogInterface.OnKeyListener onKeyListener = this.eszJ2B0a.n84TFkA9;
            if (onKeyListener != null) {
                aAnYcst.setOnKeyListener(onKeyListener);
            }
            return aAnYcst;
        }

        public MY3jR dUI84(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.q1ORKN = charSequence;
            aAnYcst.uYRSwDm = onClickListener;
            return this;
        }

        public MY3jR eLbhX59K(View view) {
            this.eszJ2B0a.dUI84 = view;
            return this;
        }

        public MY3jR eszJ2B0a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.sMxPLer = listAdapter;
            aAnYcst.c1pvtY = onClickListener;
            return this;
        }

        public Context getContext() {
            return this.eszJ2B0a.eszJ2B0a;
        }

        public MY3jR ivfTYNl(int i10) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.oZ7qYn = aAnYcst.eszJ2B0a.getText(i10);
            return this;
        }

        public MY3jR oZ7qYn(DialogInterface.OnCancelListener onCancelListener) {
            this.eszJ2B0a.rtsRj = onCancelListener;
            return this;
        }

        public MY3jR osx7Pl0E(CharSequence charSequence) {
            this.eszJ2B0a.oZ7qYn = charSequence;
            return this;
        }

        public MY3jR q1ORKN(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.sMxPLer = listAdapter;
            aAnYcst.c1pvtY = onClickListener;
            aAnYcst.ceTXybVl = i10;
            aAnYcst.egsKh = true;
            return this;
        }

        public MY3jR qLLw0g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.rjljd6i = charSequence;
            aAnYcst.qLLw0g = onClickListener;
            return this;
        }

        public MY3jR rjljd6i(DialogInterface.OnDismissListener onDismissListener) {
            this.eszJ2B0a.oyaOvpOs = onDismissListener;
            return this;
        }

        public MY3jR setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.q1ORKN = aAnYcst.eszJ2B0a.getText(i10);
            this.eszJ2B0a.uYRSwDm = onClickListener;
            return this;
        }

        public MY3jR setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.rjljd6i = aAnYcst.eszJ2B0a.getText(i10);
            this.eszJ2B0a.qLLw0g = onClickListener;
            return this;
        }

        public MY3jR setTitle(CharSequence charSequence) {
            this.eszJ2B0a.osx7Pl0E = charSequence;
            return this;
        }

        public MY3jR setView(View view) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.mK94T = view;
            aAnYcst.eImdmIyv = 0;
            aAnYcst.gA0EO = false;
            return this;
        }

        public MY3jR uTIfLNK0(int i10) {
            AlertController.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.osx7Pl0E = aAnYcst.eszJ2B0a.getText(i10);
            return this;
        }

        public AAnYcst uYRSwDm() {
            AAnYcst aAnYcstCreate = create();
            aAnYcstCreate.show();
            return aAnYcstCreate;
        }

        public MY3jR zDWsfFRp(Drawable drawable) {
            this.eszJ2B0a.zDWsfFRp = drawable;
            return this;
        }

        public MY3jR zPJpxWz(DialogInterface.OnKeyListener onKeyListener) {
            this.eszJ2B0a.n84TFkA9 = onKeyListener;
            return this;
        }

        public MY3jR(Context context, int i10) {
            this.eszJ2B0a = new AlertController.AAnYcst(new ContextThemeWrapper(context, AAnYcst.dUI84(context, i10)));
            this.aXYSYCVY = i10;
        }
    }

    public AAnYcst(Context context, int i10) {
        super(context, dUI84(context, i10));
        this.njNibPNp = new AlertController(getContext(), this, getWindow());
    }

    public static int dUI84(Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(phbrmr.MY3jR.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public Button ivfTYNl(int i10) {
        return this.njNibPNp.eLbhX59K(i10);
    }

    @Override // androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.njNibPNp.osx7Pl0E();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.njNibPNp.dUI84(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.njNibPNp.oZ7qYn(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    public ListView osx7Pl0E() {
        return this.njNibPNp.ivfTYNl();
    }

    @Override // androidx.appcompat.app.VI3TfJlk, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.njNibPNp.rJCQt16(charSequence);
    }
}
