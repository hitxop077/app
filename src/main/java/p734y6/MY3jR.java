package p734y6;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import p526r6.XbU7b;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Ly6/MY3jR;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "njNibPNp", "Ljava/lang/String;", "mTag", "zYD7SXW6", "MY3jR", "paymentsettings_debug"}, k = 1, mv = {1, 4, 0})
public final class MY3jR extends W7Cnq5 {
    public static p676w6.AAnYcst gmzPK;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String mTag;
    public HashMap vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements View.OnClickListener {
        public static final AAnYcst njNibPNp = new AAnYcst();

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p676w6.AAnYcst aAnYcst = MY3jR.gmzPK;
            if (aAnYcst != null) {
                aAnYcst.onNegative();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements View.OnClickListener {
        public static final LNd998w njNibPNp = new LNd998w();

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p676w6.AAnYcst aAnYcst = MY3jR.gmzPK;
            if (aAnYcst != null) {
                aAnYcst.onDismiss();
            }
        }
    }

    /* JADX INFO: renamed from: y6.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final MY3jR eszJ2B0a(String str, p676w6.AAnYcst listner) {
            Intrinsics.checkParameterIsNotNull(listner, "listner");
            MY3jR.gmzPK = listner;
            MY3jR mY3jR = new MY3jR();
            Bundle bundle = new Bundle();
            bundle.putString(Item.KEY_TAG, str);
            mY3jR.setArguments(bundle);
            return mY3jR;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements View.OnClickListener {
        public static final RFQ3AA8 njNibPNp = new RFQ3AA8();

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            p676w6.AAnYcst aAnYcst = MY3jR.gmzPK;
            if (aAnYcst != null) {
                aAnYcst.onPositive();
            }
        }
    }

    public void lF33E() {
        HashMap map = this.vo5p9AUA;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, XbU7b.CustomActiveSubscriptionsBottomSheetTheme);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.mTag = arguments != null ? arguments.getString(Item.KEY_TAG) : null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkParameterIsNotNull(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(p526r6.LNd998w.layout_confirm_delete_nb_username, container, false);
        View viewInflate2 = inflater.inflate(p526r6.LNd998w.layout_assist_nb_how_it_works, container, false);
        if (StringsKt.equals$default(getTag(), "delete_nb_username", false, 2, null)) {
            ((Button) viewInflate.findViewById(p526r6.RFQ3AA8.btn_cancel_delete)).setOnClickListener(AAnYcst.njNibPNp);
            ((TextView) viewInflate.findViewById(p526r6.RFQ3AA8.tv_yes_delete)).setOnClickListener(RFQ3AA8.njNibPNp);
            return viewInflate;
        }
        if (StringsKt.equals$default(getTag(), "how_it_works", false, 2, null)) {
            ((ImageView) viewInflate2.findViewById(p526r6.RFQ3AA8.iv_dismiss_assist_bottomsheet)).setOnClickListener(LNd998w.njNibPNp);
            ImageView mGifImageView = (ImageView) viewInflate2.findViewById(p526r6.RFQ3AA8.iv_how_it_works);
            ProgressBar mProgressBar = (ProgressBar) viewInflate2.findViewById(p526r6.RFQ3AA8.pb_loading_gif);
            if (getContext() != null) {
                Intrinsics.checkExpressionValueIsNotNull(mProgressBar, "mProgressBar");
                mProgressBar.setVisibility(0);
                Intrinsics.checkExpressionValueIsNotNull(mGifImageView, "mGifImageView");
                mGifImageView.setVisibility(4);
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context context = getContext();
                if (context == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(context, "context!!");
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRELbhX59K = mY3jR.eszJ2B0a(context).bJd1xA("Payment Gateway", MY3jR.class.getSimpleName()).eLbhX59K();
                Context context2 = getContext();
                c1237MY3jRELbhX59K.pIeOLUO0(context2 != null ? context2.getString(p526r6.N1vNRFSd.how_it_works_url) : null).gbFHS2(mGifImageView, new N1vNRFSd(mProgressBar, mGifImageView));
            }
        }
        return viewInflate2;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        lF33E();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView aXYSYCVY;
        public final /* synthetic */ ProgressBar eszJ2B0a;

        public N1vNRFSd(ProgressBar progressBar, ImageView imageView) {
            this.eszJ2B0a = progressBar;
            this.aXYSYCVY = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ProgressBar mProgressBar = this.eszJ2B0a;
            Intrinsics.checkExpressionValueIsNotNull(mProgressBar, "mProgressBar");
            mProgressBar.setVisibility(8);
            ImageView mGifImageView = this.aXYSYCVY;
            Intrinsics.checkExpressionValueIsNotNull(mGifImageView, "mGifImageView");
            mGifImageView.setVisibility(0);
            ImageView imageView = this.aXYSYCVY;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }
}
