package net.one97.paytm;

import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import net.one97.paytm.landingpage.widgets.IconMenuView;
import net.one97.paytm.landingpage.widgets.SignInMenuView;
import net.one97.paytm.widget.EditView;
import net.one97.paytm.widget.NotificationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ECK8f {
    public int aXYSYCVY;
    public SignInMenuView dUI84;
    public int eLbhX59K;
    public CJRActionBarBaseActivity eszJ2B0a;
    public NotificationView ivfTYNl;
    public IconMenuView oZ7qYn;
    public EditView osx7Pl0E;
    public IconMenuView rjljd6i;
    public NotificationView zDWsfFRp;

    public void aXYSYCVY(CJRActionBarBaseActivity cJRActionBarBaseActivity, IconMenuView iconMenuView) {
        this.oZ7qYn = iconMenuView;
        ((ViewGroup.MarginLayoutParams) new ActionBar.LayoutParams(-1, -2)).height = p497q7.LNd998w.f4bPf(this.eszJ2B0a);
        IconMenuView iconMenuView2 = this.oZ7qYn;
        if (iconMenuView2 != null) {
            iconMenuView2.setIconMenuVisibility(8);
            this.oZ7qYn.setIconMenuViewClickListener(this.eszJ2B0a);
        }
    }

    public void dUI84(String str) {
        if (this.osx7Pl0E != null) {
            if (str == null || str.trim().length() <= 0) {
                this.osx7Pl0E.setEditText(" ");
                this.osx7Pl0E.setClickable(false);
            } else {
                this.osx7Pl0E.setEditText(str);
                this.osx7Pl0E.setClickable(true);
                this.osx7Pl0E.setEditTextVisibility(0);
            }
        }
    }

    public void eLbhX59K(CJRActionBarBaseActivity cJRActionBarBaseActivity, EditView editView) {
        this.eszJ2B0a = cJRActionBarBaseActivity;
        this.osx7Pl0E = editView;
        int iF4bPf = p497q7.LNd998w.f4bPf(cJRActionBarBaseActivity);
        this.aXYSYCVY = iF4bPf;
        this.eLbhX59K = iF4bPf / 2;
        editView.setMainLayoutBackground(0);
        editView.setEditTextVisibility(0);
        ((ViewGroup.MarginLayoutParams) new ActionBar.LayoutParams(-1, -2)).height = this.aXYSYCVY;
        CJRActionBarBaseActivity cJRActionBarBaseActivity2 = this.eszJ2B0a;
        editView.setMainLayoutParams(this.aXYSYCVY, (cJRActionBarBaseActivity2 == null || cJRActionBarBaseActivity2.getSupportActionBar() == null) ? 0 : this.eszJ2B0a.getSupportActionBar().qLLw0g());
        int i10 = this.aXYSYCVY;
        editView.setEditTextMargin(0, i10 / 8, i10 / 8, 0);
        editView.setOnEditViewClickListener(this.eszJ2B0a);
    }

    public void eszJ2B0a(CJRActionBarBaseActivity cJRActionBarBaseActivity, IconMenuView iconMenuView) {
        this.rjljd6i = iconMenuView;
        if (iconMenuView != null) {
            this.rjljd6i.setLayoutParams(new ActionBar.LayoutParams(p497q7.LNd998w.osx7Pl0E(65), p497q7.LNd998w.osx7Pl0E(16)));
            this.rjljd6i.setIconMenuVisibility(8);
            this.rjljd6i.setIconMenuViewClickListener(this.eszJ2B0a);
        }
    }

    public void ivfTYNl(CJRActionBarBaseActivity cJRActionBarBaseActivity, SignInMenuView signInMenuView) {
        this.eszJ2B0a = cJRActionBarBaseActivity;
        this.dUI84 = signInMenuView;
        int iF4bPf = p497q7.LNd998w.f4bPf(cJRActionBarBaseActivity);
        signInMenuView.setSignInTextVisibility(8);
        ((ViewGroup.MarginLayoutParams) new ActionBar.LayoutParams(-1, -2)).height = iF4bPf;
        CJRActionBarBaseActivity cJRActionBarBaseActivity2 = this.eszJ2B0a;
        if (cJRActionBarBaseActivity2 != null && cJRActionBarBaseActivity2.getSupportActionBar() != null) {
            signInMenuView.setMainLayoutParams(signInMenuView.getTextWidth(), this.eszJ2B0a.getSupportActionBar().qLLw0g());
        }
        signInMenuView.setOnSignInMenuViewClickListener(this.eszJ2B0a);
    }

    public void oZ7qYn(int i10) {
        CJRActionBarBaseActivity cJRActionBarBaseActivity = this.eszJ2B0a;
        if (cJRActionBarBaseActivity == null || cJRActionBarBaseActivity.isFinishing()) {
            return;
        }
        this.osx7Pl0E.setMainLayoutParams(i10, this.eszJ2B0a.getSupportActionBar().qLLw0g());
    }

    public void osx7Pl0E(CJRActionBarBaseActivity cJRActionBarBaseActivity, NotificationView notificationView) {
        if (p497q7.Lx1jI.wzitIAJ8() > 11) {
            new android.app.ActionBar.LayoutParams(-1, -2).height = this.aXYSYCVY;
        } else {
            ((ViewGroup.MarginLayoutParams) new ActionBar.LayoutParams(-1, -2)).height = this.aXYSYCVY;
        }
        this.eszJ2B0a = cJRActionBarBaseActivity;
        int iF4bPf = p497q7.LNd998w.f4bPf(cJRActionBarBaseActivity);
        this.aXYSYCVY = iF4bPf;
        this.eLbhX59K = iF4bPf / 2;
        if (notificationView != null) {
            this.ivfTYNl = notificationView;
            notificationView.setMainLayoutTag("updates_count");
            notificationView.setImageBackground(R.drawable.icon_notifications);
            notificationView.setNotificationTextVisibility(8);
            if (this.eszJ2B0a.getSupportActionBar() != null) {
                notificationView.setMainLayoutParams(this.aXYSYCVY, this.eszJ2B0a.getSupportActionBar().qLLw0g());
            }
            int i10 = this.aXYSYCVY;
            notificationView.setNotificationTextMargin(0, i10 / 5, i10 / 4, 0);
            notificationView.setOnNotificationViewClickListener(this.eszJ2B0a);
        }
    }

    public void q1ORKN() {
        CJRActionBarBaseActivity cJRActionBarBaseActivity = this.eszJ2B0a;
        if (cJRActionBarBaseActivity == null || cJRActionBarBaseActivity.isFinishing()) {
            return;
        }
        SignInMenuView signInMenuView = this.dUI84;
        signInMenuView.setMainLayoutParams(signInMenuView.getTextWidth(), this.eszJ2B0a.getSupportActionBar().qLLw0g());
    }

    public void qLLw0g(int i10) {
        NotificationView notificationView = this.zDWsfFRp;
        if (notificationView != null) {
            notificationView.setNotificationTextVisibility(i10);
        }
    }

    public void rjljd6i(int i10) {
        IconMenuView iconMenuView = this.oZ7qYn;
        if (iconMenuView != null) {
            iconMenuView.setIconMenuVisibility(i10);
        }
    }

    public void uTIfLNK0(String str) {
        if (this.dUI84 != null) {
            if (str == null || str.trim().length() <= 0) {
                this.dUI84.setEditText(" ");
                this.dUI84.setClickable(false);
            } else {
                this.dUI84.setEditText(str);
                this.dUI84.setClickable(true);
                this.dUI84.setSignInTextVisibility(0);
                q1ORKN();
            }
        }
    }

    public void uYRSwDm(int i10) {
        SignInMenuView signInMenuView = this.dUI84;
        if (signInMenuView != null) {
            signInMenuView.setSignInTextVisibility(i10);
        }
    }

    public void zDWsfFRp(CJRActionBarBaseActivity cJRActionBarBaseActivity, NotificationView notificationView) {
        if (p497q7.Lx1jI.wzitIAJ8() > 11) {
            new android.app.ActionBar.LayoutParams(-1, -2).height = this.aXYSYCVY;
        } else {
            ((ViewGroup.MarginLayoutParams) new ActionBar.LayoutParams(-1, -2)).height = this.aXYSYCVY;
        }
        this.eszJ2B0a = cJRActionBarBaseActivity;
        int iF4bPf = p497q7.LNd998w.f4bPf(cJRActionBarBaseActivity);
        this.aXYSYCVY = iF4bPf;
        this.eLbhX59K = iF4bPf / 2;
        if (notificationView != null) {
            this.zDWsfFRp = notificationView;
            notificationView.setImageBackground(R.drawable.ic_cart_dark_smiley);
            notificationView.setNotificationTextVisibility(8);
            if (this.eszJ2B0a.getSupportActionBar() != null) {
                notificationView.setMainLayoutParams(this.aXYSYCVY, this.eszJ2B0a.getSupportActionBar().qLLw0g());
            }
            int i10 = this.aXYSYCVY;
            notificationView.setNotificationTextMargin(0, i10 / 5, i10 / 4, 0);
            notificationView.setOnNotificationViewClickListener(this.eszJ2B0a);
        }
    }

    public void zPJpxWz(String str) {
        NotificationView notificationView = this.zDWsfFRp;
        if (notificationView != null) {
            notificationView.setNotificationText(str, this.aXYSYCVY);
            this.zDWsfFRp.setNotificationTextVisibility(0);
        }
    }
}
