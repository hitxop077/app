package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, HicDZW.MY3jR {
    public RFQ3AA8 gmzPK;
    public N1vNRFSd njNibPNp;
    public androidx.appcompat.app.AAnYcst vo5p9AUA;
    public HicDZW.MY3jR zYD7SXW6;

    public XbU7b(N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
    }

    @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
    public boolean aXYSYCVY(N1vNRFSd n1vNRFSd) {
        HicDZW.MY3jR mY3jR = this.zYD7SXW6;
        if (mY3jR != null) {
            return mY3jR.aXYSYCVY(n1vNRFSd);
        }
        return false;
    }

    public void eLbhX59K() {
        androidx.appcompat.app.AAnYcst aAnYcst = this.vo5p9AUA;
        if (aAnYcst != null) {
            aAnYcst.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
    public void eszJ2B0a(N1vNRFSd n1vNRFSd, boolean z10) {
        if (z10 || n1vNRFSd == this.njNibPNp) {
            eLbhX59K();
        }
        HicDZW.MY3jR mY3jR = this.zYD7SXW6;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(n1vNRFSd, z10);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.njNibPNp.aNB31q((W7Cnq5) this.gmzPK.aXYSYCVY().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.gmzPK.eszJ2B0a(this.njNibPNp, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.vo5p9AUA.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.vo5p9AUA.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.njNibPNp.ivfTYNl(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.njNibPNp.performShortcut(i10, keyEvent, 0);
    }

    public void zDWsfFRp(IBinder iBinder) {
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(n1vNRFSd.sMxPLer());
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(mY3jR.getContext(), phbrmr.W7Cnq5.abc_list_menu_item_layout);
        this.gmzPK = rfq3aa8;
        rfq3aa8.rjljd6i(this);
        this.njNibPNp.aXYSYCVY(this.gmzPK);
        mY3jR.eszJ2B0a(this.gmzPK.aXYSYCVY(), this);
        View viewETQUrp = n1vNRFSd.eTQUrp();
        if (viewETQUrp != null) {
            mY3jR.eLbhX59K(viewETQUrp);
        } else {
            mY3jR.zDWsfFRp(n1vNRFSd.eImdmIyv()).setTitle(n1vNRFSd.mK94T());
        }
        mY3jR.zPJpxWz(this);
        androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.create();
        this.vo5p9AUA = aAnYcstCreate;
        aAnYcstCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.vo5p9AUA.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.vo5p9AUA.show();
    }
}
