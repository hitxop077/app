package net.one97.paytm.oauth.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.Db8eU7XV;
import net.one97.paytm.oauth.utils.ZKBAd;
import p261ig.U080F;
import p261ig.VVpVRy;
import p385mg.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/oauth/view/PasswordStrengthLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "password", "", "zPJpxWz", "(Ljava/lang/String;)V", "getPasswordStrengthText", "()Ljava/lang/String;", "qLLw0g", "()V", "Lmg/NUIvmoc;", "njNibPNp", "Lmg/NUIvmoc;", "binding", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PasswordStrengthLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public NUIvmoc binding;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Db8eU7XV.values().length];
            try {
                iArr[Db8eU7XV.WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Db8eU7XV.AVERAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Db8eU7XV.STRONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PasswordStrengthLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String getPasswordStrengthText() {
        AppCompatTextView appCompatTextView;
        NUIvmoc nUIvmoc = this.binding;
        return String.valueOf((nUIvmoc == null || (appCompatTextView = nUIvmoc.ca3iT) == null) ? null : appCompatTextView.getText());
    }

    public final void qLLw0g() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        AppCompatImageView appCompatImageView4;
        AppCompatImageView appCompatImageView5;
        AppCompatImageView appCompatImageView6;
        AppCompatImageView appCompatImageView7;
        AppCompatImageView appCompatImageView8;
        NUIvmoc nUIvmoc = this.binding;
        if (nUIvmoc != null && (appCompatImageView8 = nUIvmoc.gmzPK) != null) {
            appCompatImageView8.setBackgroundResource(U080F.pwd_strength_inactive_bg);
        }
        NUIvmoc nUIvmoc2 = this.binding;
        if (nUIvmoc2 != null && (appCompatImageView7 = nUIvmoc2.gmzPK) != null) {
            appCompatImageView7.setImageResource(U080F.ic_vector_check_grey);
        }
        NUIvmoc nUIvmoc3 = this.binding;
        if (nUIvmoc3 != null && (appCompatImageView6 = nUIvmoc3.xINpNt2d) != null) {
            appCompatImageView6.setBackgroundResource(U080F.pwd_strength_inactive_bg);
        }
        NUIvmoc nUIvmoc4 = this.binding;
        if (nUIvmoc4 != null && (appCompatImageView5 = nUIvmoc4.xINpNt2d) != null) {
            appCompatImageView5.setImageResource(U080F.ic_vector_check_grey);
        }
        NUIvmoc nUIvmoc5 = this.binding;
        if (nUIvmoc5 != null && (appCompatImageView4 = nUIvmoc5.vo5p9AUA) != null) {
            appCompatImageView4.setBackgroundResource(U080F.pwd_strength_inactive_bg);
        }
        NUIvmoc nUIvmoc6 = this.binding;
        if (nUIvmoc6 != null && (appCompatImageView3 = nUIvmoc6.vo5p9AUA) != null) {
            appCompatImageView3.setImageResource(U080F.ic_vector_check_grey);
        }
        NUIvmoc nUIvmoc7 = this.binding;
        if (nUIvmoc7 != null && (appCompatImageView2 = nUIvmoc7.zYD7SXW6) != null) {
            appCompatImageView2.setBackgroundResource(U080F.pwd_strength_inactive_bg);
        }
        NUIvmoc nUIvmoc8 = this.binding;
        if (nUIvmoc8 == null || (appCompatImageView = nUIvmoc8.zYD7SXW6) == null) {
            return;
        }
        appCompatImageView.setImageResource(U080F.ic_vector_check_grey);
    }

    public final void zPJpxWz(String password) {
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        AppCompatImageView appCompatImageView4;
        AppCompatImageView appCompatImageView5;
        AppCompatImageView appCompatImageView6;
        AppCompatImageView appCompatImageView7;
        AppCompatImageView appCompatImageView8;
        AppCompatImageView appCompatImageView9;
        AppCompatImageView appCompatImageView10;
        AppCompatImageView appCompatImageView11;
        AppCompatImageView appCompatImageView12;
        AppCompatImageView appCompatImageView13;
        AppCompatImageView appCompatImageView14;
        AppCompatImageView appCompatImageView15;
        AppCompatImageView appCompatImageView16;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        AppCompatTextView appCompatTextView6;
        Intrinsics.checkNotNullParameter(password, "password");
        if (password.length() == 0) {
            NUIvmoc nUIvmoc = this.binding;
            if (nUIvmoc != null && (appCompatTextView6 = nUIvmoc.ca3iT) != null) {
                appCompatTextView6.setText("--");
            }
            NUIvmoc nUIvmoc2 = this.binding;
            if (nUIvmoc2 != null && (appCompatTextView5 = nUIvmoc2.ca3iT) != null) {
                appCompatTextView5.setTextColor(RFQ3AA8.eLbhX59K(getContext(), VVpVRy.color_999999));
            }
            qLLw0g();
            return;
        }
        Db8eU7XV.MY3jR mY3jR = Db8eU7XV.Companion;
        Db8eU7XV db8eU7XVEszJ2B0a = mY3jR.eszJ2B0a(password);
        int i10 = MY3jR.eszJ2B0a[db8eU7XVEszJ2B0a.ordinal()];
        if (i10 == 1) {
            NUIvmoc nUIvmoc3 = this.binding;
            if (nUIvmoc3 != null && (appCompatTextView = nUIvmoc3.ca3iT) != null) {
                appCompatTextView.setText(getContext().getString(p261ig.NUIvmoc.lbl_strength_weak));
            }
        } else if (i10 == 2) {
            NUIvmoc nUIvmoc4 = this.binding;
            if (nUIvmoc4 != null && (appCompatTextView3 = nUIvmoc4.ca3iT) != null) {
                appCompatTextView3.setText(getContext().getString(p261ig.NUIvmoc.lbl_strength_average));
            }
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            NUIvmoc nUIvmoc5 = this.binding;
            if (nUIvmoc5 != null && (appCompatTextView4 = nUIvmoc5.ca3iT) != null) {
                appCompatTextView4.setText(getContext().getString(p261ig.NUIvmoc.lbl_strength_strong));
            }
        }
        NUIvmoc nUIvmoc6 = this.binding;
        if (nUIvmoc6 != null && (appCompatTextView2 = nUIvmoc6.ca3iT) != null) {
            appCompatTextView2.setTextColor(db8eU7XVEszJ2B0a.getColor());
        }
        if (password.length() >= 5) {
            NUIvmoc nUIvmoc7 = this.binding;
            if (nUIvmoc7 != null && (appCompatImageView16 = nUIvmoc7.gmzPK) != null) {
                appCompatImageView16.setBackgroundResource(U080F.pwd_strength_active_bg);
            }
            NUIvmoc nUIvmoc8 = this.binding;
            if (nUIvmoc8 != null && (appCompatImageView15 = nUIvmoc8.gmzPK) != null) {
                appCompatImageView15.setImageResource(U080F.ic_vector_check_green);
            }
        } else {
            NUIvmoc nUIvmoc9 = this.binding;
            if (nUIvmoc9 != null && (appCompatImageView2 = nUIvmoc9.gmzPK) != null) {
                appCompatImageView2.setBackgroundResource(U080F.pwd_strength_inactive_bg);
            }
            NUIvmoc nUIvmoc10 = this.binding;
            if (nUIvmoc10 != null && (appCompatImageView = nUIvmoc10.gmzPK) != null) {
                appCompatImageView.setImageResource(U080F.ic_vector_check_grey);
            }
        }
        if (mY3jR.oZ7qYn()) {
            NUIvmoc nUIvmoc11 = this.binding;
            if (nUIvmoc11 != null && (appCompatImageView14 = nUIvmoc11.xINpNt2d) != null) {
                appCompatImageView14.setBackgroundResource(U080F.pwd_strength_active_bg);
            }
            NUIvmoc nUIvmoc12 = this.binding;
            if (nUIvmoc12 != null && (appCompatImageView13 = nUIvmoc12.xINpNt2d) != null) {
                appCompatImageView13.setImageResource(U080F.ic_vector_check_green);
            }
        } else {
            NUIvmoc nUIvmoc13 = this.binding;
            if (nUIvmoc13 != null && (appCompatImageView4 = nUIvmoc13.xINpNt2d) != null) {
                appCompatImageView4.setBackgroundResource(U080F.pwd_strength_inactive_bg);
            }
            NUIvmoc nUIvmoc14 = this.binding;
            if (nUIvmoc14 != null && (appCompatImageView3 = nUIvmoc14.xINpNt2d) != null) {
                appCompatImageView3.setImageResource(U080F.ic_vector_check_grey);
            }
        }
        if (mY3jR.ivfTYNl()) {
            NUIvmoc nUIvmoc15 = this.binding;
            if (nUIvmoc15 != null && (appCompatImageView12 = nUIvmoc15.vo5p9AUA) != null) {
                appCompatImageView12.setBackgroundResource(U080F.pwd_strength_active_bg);
            }
            NUIvmoc nUIvmoc16 = this.binding;
            if (nUIvmoc16 != null && (appCompatImageView11 = nUIvmoc16.vo5p9AUA) != null) {
                appCompatImageView11.setImageResource(U080F.ic_vector_check_green);
            }
        } else {
            NUIvmoc nUIvmoc17 = this.binding;
            if (nUIvmoc17 != null && (appCompatImageView6 = nUIvmoc17.vo5p9AUA) != null) {
                appCompatImageView6.setBackgroundResource(U080F.pwd_strength_inactive_bg);
            }
            NUIvmoc nUIvmoc18 = this.binding;
            if (nUIvmoc18 != null && (appCompatImageView5 = nUIvmoc18.vo5p9AUA) != null) {
                appCompatImageView5.setImageResource(U080F.ic_vector_check_grey);
            }
        }
        if (mY3jR.osx7Pl0E()) {
            NUIvmoc nUIvmoc19 = this.binding;
            if (nUIvmoc19 != null && (appCompatImageView10 = nUIvmoc19.zYD7SXW6) != null) {
                appCompatImageView10.setBackgroundResource(U080F.pwd_strength_active_bg);
            }
            NUIvmoc nUIvmoc20 = this.binding;
            if (nUIvmoc20 == null || (appCompatImageView9 = nUIvmoc20.zYD7SXW6) == null) {
                return;
            }
            appCompatImageView9.setImageResource(U080F.ic_vector_check_green);
            return;
        }
        NUIvmoc nUIvmoc21 = this.binding;
        if (nUIvmoc21 != null && (appCompatImageView8 = nUIvmoc21.zYD7SXW6) != null) {
            appCompatImageView8.setBackgroundResource(U080F.pwd_strength_inactive_bg);
        }
        NUIvmoc nUIvmoc22 = this.binding;
        if (nUIvmoc22 == null || (appCompatImageView7 = nUIvmoc22.zYD7SXW6) == null) {
            return;
        }
        appCompatImageView7.setImageResource(U080F.ic_vector_check_grey);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PasswordStrengthLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PasswordStrengthLayout(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordStrengthLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        NUIvmoc nUIvmocELbhX59K = NUIvmoc.eLbhX59K(LayoutInflater.from(context));
        this.binding = nUIvmocELbhX59K;
        ConstraintLayout root = nUIvmocELbhX59K != null ? nUIvmocELbhX59K.getRoot() : null;
        if (root != null) {
            root.setId(View.generateViewId());
        }
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        addView(root);
        rfq3aa8.mTWLV(this);
        if (root != null) {
            ZKBAd.eLbhX59K(rfq3aa8, root, this);
        }
    }
}
