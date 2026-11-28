package K9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.LottieAnimationView;
import com.travel.train.databinding.PreTIrctcPasswordBottomSheetBinding;
import com.travel.train.utils.CJRTrainUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u0000 Y2\u00020\u0001:\u0004Z[\\]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010'\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0003J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u00020\b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\b03H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\u0003J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0003J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\u0003R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR$\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020U\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006^"}, d2 = {"LK9/AXWzg4r;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", Item.KEY_TAG, "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", p497q7.SFMiYa.CONTACT_MSG, "LK9/AXWzg4r$AAnYcst;", "contactType", "verQq", "(Ljava/lang/String;LK9/AXWzg4r$AAnYcst;)V", "k5jtefQd", "key", "kizXFy", "(Ljava/lang/String;)Ljava/lang/String;", "onResume", "onPause", "onDestroyView", "eKMa02P", "nZA6mbkU", "wfoNLtWI", "aDAs2Wj", "url", "xdu68", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "action", "bPMWP", "(Lkotlin/jvm/functions/Function0;)V", "ncaY0ovd", "l67YuttP", "", "eYV4OT", "()Z", "oTNo2", "zQo6G", "Lcom/travel/train/databinding/PreTIrctcPasswordBottomSheetBinding;", "njNibPNp", "Lcom/travel/train/databinding/PreTIrctcPasswordBottomSheetBinding;", "binding", "LK9/AXWzg4r$RFQ3AA8;", "vo5p9AUA", "LK9/AXWzg4r$RFQ3AA8;", "listener", "LK9/AXWzg4r$LNd998w;", "gmzPK", "LK9/AXWzg4r$LNd998w;", "currentState", "zYD7SXW6", "previousState", "Landroid/os/Handler;", "xINpNt2d", "Landroid/os/Handler;", "handler", "Ljava/lang/Runnable;", "fdmP9GD", "Ljava/lang/Runnable;", "stateTransitionRunnable", "", "", "vskcqLTQ", "Ljava/util/Map;", "mEventData", "pz7TsV", "MY3jR", "LNd998w", "AAnYcst", "RFQ3AA8", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AXWzg4r extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Runnable stateTransitionRunnable;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LNd998w currentState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PreTIrctcPasswordBottomSheetBinding binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RFQ3AA8 listener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Map mEventData;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public LNd998w previousState;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        PHONE,
        EMAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        SENDING_PASSWORD,
        PASSWORD_SENT,
        AUTOFILL_PROMPT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LNd998w> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: K9.AXWzg4r$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AXWzg4r eszJ2B0a(LNd998w state, String contact, AAnYcst contactType, Map map) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(contact, "contact");
            Intrinsics.checkNotNullParameter(contactType, "contactType");
            AXWzg4r aXWzg4r = new AXWzg4r();
            Bundle bundle = new Bundle();
            bundle.putInt("state", state.ordinal());
            bundle.putString(p497q7.SFMiYa.CONTACT_MSG, contact);
            bundle.putInt("contact_type", contactType.ordinal());
            if (map != null) {
                bundle.putSerializable("event_data", new HashMap(map));
            }
            aXWzg4r.setArguments(bundle);
            return aXWzg4r;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class N1vNRFSd {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.values().length];
            try {
                iArr[LNd998w.SENDING_PASSWORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LNd998w.PASSWORD_SENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LNd998w.AUTOFILL_PROMPT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[AAnYcst.values().length];
            try {
                iArr2[AAnYcst.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AAnYcst.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void oFBLnx7(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends AnimatorListenerAdapter {
        public final /* synthetic */ Button eszJ2B0a;

        public XbU7b(Button button) {
            this.eszJ2B0a = button;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.setTranslationY(0.0f);
            this.eszJ2B0a.setAlpha(1.0f);
        }
    }

    public static final void awwDYus(AXWzg4r aXWzg4r, View view) {
        aXWzg4r.dismissAllowingStateLoss();
    }

    public static final AXWzg4r cHqesYC(LNd998w lNd998w, String str, AAnYcst aAnYcst, Map map) {
        return INSTANCE.eszJ2B0a(lNd998w, str, aAnYcst, map);
    }

    public static final Unit dtqdTx(AXWzg4r aXWzg4r) {
        Object[] array = AAnYcst.getEntries().toArray(new AAnYcst[0]);
        Bundle arguments = aXWzg4r.getArguments();
        int i10 = arguments != null ? arguments.getInt("contact_type", AAnYcst.PHONE.ordinal()) : AAnYcst.PHONE.ordinal();
        int i11 = N1vNRFSd.aXYSYCVY[((AAnYcst) ((i10 < 0 || i10 >= array.length) ? AAnYcst.PHONE : array[i10])).ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            aXWzg4r.dismissAllowingStateLoss();
        } else if (aXWzg4r.eYV4OT()) {
            RFQ3AA8 rfq3aa8 = aXWzg4r.listener;
            if (rfq3aa8 != null) {
                rfq3aa8.oFBLnx7(false);
            }
            aXWzg4r.dismissAllowingStateLoss();
        } else {
            aXWzg4r.k5jtefQd();
        }
        return Unit.INSTANCE;
    }

    private final void eKMa02P() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.currentState = ((LNd998w[]) LNd998w.getEntries().toArray(new LNd998w[0]))[arguments.getInt("state")];
            Map map = null;
            if (Build.VERSION.SDK_INT >= 33) {
                Serializable serializable = arguments.getSerializable("event_data", HashMap.class);
                if (serializable instanceof Map) {
                    map = (Map) serializable;
                }
            } else {
                Serializable serializable2 = arguments.getSerializable("event_data");
                if (serializable2 instanceof Map) {
                    map = (Map) serializable2;
                }
            }
            this.mEventData = map;
        }
    }

    private final void nZA6mbkU() {
        PreTIrctcPasswordBottomSheetBinding preTIrctcPasswordBottomSheetBinding = this.binding;
        if (preTIrctcPasswordBottomSheetBinding != null) {
            preTIrctcPasswordBottomSheetBinding.ivClose.setOnClickListener(new View.OnClickListener() { // from class: K9.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.awwDYus(this.njNibPNp, view);
                }
            });
            preTIrctcPasswordBottomSheetBinding.btnAutofillPassword.setOnClickListener(new View.OnClickListener() { // from class: K9.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.sxFvHXY(this.njNibPNp, view);
                }
            });
        }
    }

    public static final void rVUZ0kT(AXWzg4r aXWzg4r, Function0 function0) {
        if (!aXWzg4r.isAdded() || aXWzg4r.isRemoving()) {
            return;
        }
        function0.invoke();
    }

    public static final void sxFvHXY(AXWzg4r aXWzg4r, View view) {
        CJRTrainUtils.d3penA("train_irctc_page", aXWzg4r.kizXFy("sourceStationCode"), aXWzg4r.kizXFy("destinationStationCode"), aXWzg4r.kizXFy("departureDate"), aXWzg4r.kizXFy(Item.KEY_CLASS), aXWzg4r.kizXFy("booking_status"), null, aXWzg4r.kizXFy(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_forgot_password_informative_autofill_password_clicked", "/trains/irctc", aXWzg4r.requireContext(), null);
        aXWzg4r.dismissAllowingStateLoss();
        RFQ3AA8 rfq3aa8 = aXWzg4r.listener;
        if (rfq3aa8 != null) {
            rfq3aa8.oFBLnx7(true);
        }
    }

    public static final boolean y2LsG(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return i10 == 4;
    }

    public static final void yhZm6(Button button) {
        int height = button.getHeight();
        float f10 = height > 0 ? height : 100.0f;
        button.setTranslationY(f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(button, "translationY", f10, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(button, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat.addListener(new XbU7b(button));
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
    }

    public static final Unit zHXKq7(AXWzg4r aXWzg4r) {
        String string;
        Bundle arguments = aXWzg4r.getArguments();
        if (arguments == null || (string = arguments.getString(p497q7.SFMiYa.CONTACT_MSG)) == null) {
            string = "";
        }
        Object[] array = AAnYcst.getEntries().toArray(new AAnYcst[0]);
        Bundle arguments2 = aXWzg4r.getArguments();
        int i10 = arguments2 != null ? arguments2.getInt("contact_type", AAnYcst.PHONE.ordinal()) : AAnYcst.PHONE.ordinal();
        aXWzg4r.verQq(string, (AAnYcst) ((i10 < 0 || i10 >= array.length) ? AAnYcst.PHONE : array[i10]));
        return Unit.INSTANCE;
    }

    public final void aDAs2Wj() {
        String string;
        String str;
        PreTIrctcPasswordBottomSheetBinding preTIrctcPasswordBottomSheetBinding = this.binding;
        if (preTIrctcPasswordBottomSheetBinding != null) {
            ImageView ivClose = preTIrctcPasswordBottomSheetBinding.ivClose;
            Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
            ivClose.setVisibility(8);
            Button btnAutofillPassword = preTIrctcPasswordBottomSheetBinding.btnAutofillPassword;
            Intrinsics.checkNotNullExpressionValue(btnAutofillPassword, "btnAutofillPassword");
            btnAutofillPassword.setVisibility(8);
            preTIrctcPasswordBottomSheetBinding.tvTitle.setText(getString(F9.W7Cnq5.irctc_password_sending_title));
            Bundle arguments = getArguments();
            String string2 = arguments != null ? arguments.getString(p497q7.SFMiYa.CONTACT_MSG) : null;
            if (string2 == null) {
                string2 = "";
            }
            Object[] array = AAnYcst.getEntries().toArray(new AAnYcst[0]);
            Bundle arguments2 = getArguments();
            int i10 = arguments2 != null ? arguments2.getInt("contact_type", AAnYcst.PHONE.ordinal()) : AAnYcst.PHONE.ordinal();
            AAnYcst aAnYcst = (AAnYcst) ((i10 < 0 || i10 >= array.length) ? AAnYcst.PHONE : array[i10]);
            TextView textView = preTIrctcPasswordBottomSheetBinding.tvDescription;
            int[] iArr = N1vNRFSd.aXYSYCVY;
            int i11 = iArr[aAnYcst.ordinal()];
            if (i11 == 1) {
                string = getString(F9.W7Cnq5.irctc_password_sending_description_phone, string2);
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                string = getString(F9.W7Cnq5.irctc_password_sending_description_email, string2);
            }
            textView.setText(string);
            int i12 = iArr[aAnYcst.ordinal()];
            if (i12 == 1) {
                str = "https://paytm-travel-mum-akamai.paytm.com/trains/images/pass_sending_mobile.json";
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "https://paytm-travel-mum-akamai.paytm.com/trains/images/pass_sending_email.json";
            }
            xdu68(str);
        }
        bPMWP(new Function0() { // from class: K9.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.zHXKq7(this.njNibPNp);
            }
        });
    }

    public final void bPMWP(final Function0 action) {
        ncaY0ovd();
        Runnable runnable = new Runnable() { // from class: K9.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.rVUZ0kT(this.njNibPNp, action);
            }
        };
        this.stateTransitionRunnable = runnable;
        Handler handler = this.handler;
        Intrinsics.checkNotNull(runnable);
        handler.postDelayed(runnable, 2000L);
    }

    public final boolean eYV4OT() {
        Context context = getContext();
        if (context != null) {
            return com.paytm.utility.permission.VVpVRy.eLbhX59K(context, "android.permission.READ_SMS");
        }
        return false;
    }

    public final void k5jtefQd() {
        CJRTrainUtils.d3penA("train_irctc_page", kizXFy("sourceStationCode"), kizXFy("destinationStationCode"), kizXFy("departureDate"), kizXFy(Item.KEY_CLASS), kizXFy("booking_status"), null, kizXFy(p497q7.SFMiYa.EXTRA_TRAIN_QUOTA), null, null, "irctc_forgot_password_informative_autofill_sheet_loaded", "/trains/irctc", requireContext(), null);
        this.currentState = LNd998w.AUTOFILL_PROMPT;
        wfoNLtWI();
    }

    public final String kizXFy(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = this.mEventData;
        if (map == null || (obj = map.get(key)) == null) {
            return null;
        }
        return obj.toString();
    }

    public final void l67YuttP() {
        String string;
        String string2;
        String str;
        PreTIrctcPasswordBottomSheetBinding preTIrctcPasswordBottomSheetBinding = this.binding;
        if (preTIrctcPasswordBottomSheetBinding != null) {
            ImageView ivClose = preTIrctcPasswordBottomSheetBinding.ivClose;
            Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
            ivClose.setVisibility(8);
            Button btnAutofillPassword = preTIrctcPasswordBottomSheetBinding.btnAutofillPassword;
            Intrinsics.checkNotNullExpressionValue(btnAutofillPassword, "btnAutofillPassword");
            btnAutofillPassword.setVisibility(8);
            preTIrctcPasswordBottomSheetBinding.tvTitle.setText(getString(F9.W7Cnq5.irctc_password_sent_title));
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString(p497q7.SFMiYa.CONTACT_MSG)) == null) {
                string = "";
            }
            Object[] array = AAnYcst.getEntries().toArray(new AAnYcst[0]);
            Bundle arguments2 = getArguments();
            int i10 = arguments2 != null ? arguments2.getInt("contact_type", AAnYcst.PHONE.ordinal()) : AAnYcst.PHONE.ordinal();
            AAnYcst aAnYcst = (AAnYcst) ((i10 < 0 || i10 >= array.length) ? AAnYcst.PHONE : array[i10]);
            TextView textView = preTIrctcPasswordBottomSheetBinding.tvDescription;
            int[] iArr = N1vNRFSd.aXYSYCVY;
            int i11 = iArr[aAnYcst.ordinal()];
            if (i11 == 1) {
                string2 = getString(F9.W7Cnq5.irctc_password_sent_description_phone, string);
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                string2 = getString(F9.W7Cnq5.irctc_password_sent_description_email, string);
            }
            textView.setText(string2);
            int i12 = iArr[aAnYcst.ordinal()];
            if (i12 == 1) {
                str = "https://paytm-travel-mum-akamai.paytm.com/trains/images/pass_sent_mobile.json";
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "https://paytm-travel-mum-akamai.paytm.com/trains/images/pass_sent_email_v2.json";
            }
            xdu68(str);
        }
        bPMWP(new Function0() { // from class: K9.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AXWzg4r.dtqdTx(this.njNibPNp);
            }
        });
    }

    public final void ncaY0ovd() {
        Runnable runnable = this.stateTransitionRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.stateTransitionRunnable = null;
        }
    }

    public final void oTNo2() {
        ncaY0ovd();
        PreTIrctcPasswordBottomSheetBinding preTIrctcPasswordBottomSheetBinding = this.binding;
        if (preTIrctcPasswordBottomSheetBinding != null) {
            ImageView ivClose = preTIrctcPasswordBottomSheetBinding.ivClose;
            Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
            ivClose.setVisibility(0);
            preTIrctcPasswordBottomSheetBinding.tvTitle.setText(getString(F9.W7Cnq5.irctc_password_autofill_title));
            preTIrctcPasswordBottomSheetBinding.tvDescription.setText(getString(F9.W7Cnq5.irctc_password_autofill_description));
            zQo6G();
            xdu68("https://paytm-travel-mum-akamai.paytm.com/trains/images/pass_autofill.json");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ssvz6b3.MY3jR.aXYSYCVY(context);
        if (context instanceof RFQ3AA8) {
            this.listener = (RFQ3AA8) context;
        }
        if (getParentFragment() instanceof RFQ3AA8) {
            androidx.lifecycle.RkdvoZ parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.travel.train.fragment.FJRIrctcPasswordBottomSheetFragment.IrctcPasswordBottomSheetListener");
            this.listener = (RFQ3AA8) parentFragment;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, F9.GU39Hcg.TrainBottomSheetStyle);
        setCancelable(false);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: K9.U080F
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return AXWzg4r.y2LsG(dialogInterface, i10, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PreTIrctcPasswordBottomSheetBinding preTIrctcPasswordBottomSheetBindingInflate = PreTIrctcPasswordBottomSheetBinding.inflate(inflater, container, false);
        this.binding = preTIrctcPasswordBottomSheetBindingInflate;
        if (preTIrctcPasswordBottomSheetBindingInflate != null) {
            return preTIrctcPasswordBottomSheetBindingInflate.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        LottieAnimationView lottieAnimationView;
        ncaY0ovd();
        PreTIrctcPasswordBottomSheetBinding preTIrctcPasswordBottomSheetBinding = this.binding;
        if (preTIrctcPasswordBottomSheetBinding != null && (lottieAnimationView = preTIrctcPasswordBottomSheetBinding.ivPassword) != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.clearAnimation();
        }
        this.binding = null;
        this.listener = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ncaY0ovd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ssvz6b3.MY3jR.aXYSYCVY(activity);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        eKMa02P();
        nZA6mbkU();
        wfoNLtWI();
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager fragmentManager, String tag) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        if (tag == null) {
            tag = "FJRIrctcPasswordBottomSheetFragment";
        }
        uvR31TdRtsRj.ivfTYNl(this, tag);
        uvR31TdRtsRj.uTIfLNK0();
    }

    public final void wfoNLtWI() {
        LNd998w lNd998w = this.currentState;
        int i10 = lNd998w == null ? -1 : N1vNRFSd.eszJ2B0a[lNd998w.ordinal()];
        if (i10 == 1) {
            aDAs2Wj();
        } else if (i10 == 2) {
            l67YuttP();
        } else if (i10 == 3) {
            oTNo2();
        }
        this.previousState = this.currentState;
    }

    public final void xdu68(String url) {
        LottieAnimationView lottieAnimationView;
        PreTIrctcPasswordBottomSheetBinding preTIrctcPasswordBottomSheetBinding = this.binding;
        if (preTIrctcPasswordBottomSheetBinding == null || (lottieAnimationView = preTIrctcPasswordBottomSheetBinding.ivPassword) == null) {
            return;
        }
        lottieAnimationView.setAnimationFromUrl(url);
        lottieAnimationView.playAnimation();
        lottieAnimationView.setRepeatCount(-1);
    }

    public final void zQo6G() {
        final Button button;
        PreTIrctcPasswordBottomSheetBinding preTIrctcPasswordBottomSheetBinding = this.binding;
        if (preTIrctcPasswordBottomSheetBinding == null || (button = preTIrctcPasswordBottomSheetBinding.btnAutofillPassword) == null) {
            return;
        }
        button.setAlpha(0.0f);
        button.setVisibility(0);
        button.post(new Runnable() { // from class: K9.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.yhZm6(button);
            }
        });
    }

    public final void verQq(String contact, AAnYcst contactType) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(contactType, pJAFbdR.rhgAzHiFNVfZ);
        this.currentState = LNd998w.PASSWORD_SENT;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString(p497q7.SFMiYa.CONTACT_MSG, contact);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.putInt("contact_type", contactType.ordinal());
        }
        wfoNLtWI();
    }
}
