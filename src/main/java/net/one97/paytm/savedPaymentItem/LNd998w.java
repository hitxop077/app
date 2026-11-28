package net.one97.paytm.savedPaymentItem;

import Yc.XbU7b;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.GAJbYy;
import net.one97.paytm.R;
import net.one97.paytm.savedPaymentItem.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0003J\u0011\u0010\u0010\u001a\u00020\t*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u00020\t*\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/savedPaymentItem/LNd998w;", "Lnet/one97/paytm/savedPaymentItem/MY3jR;", "<init>", "()V", "", "getLayoutId", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "initView", "zECWbFJ", "zQo6G", "Lcom/airbnb/lottie/LottieAnimationView;", "startAnimation", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "tGEOvI2", "Lzm/AAnYcst;", "savedCard", "", "cvv", "oBgel", "(Lzm/AAnYcst;Ljava/lang/String;)V", "vo5p9AUA", "Lzm/AAnYcst;", "mSavedCard", "gmzPK", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w extends MY3jR {
    public static GAJbYy xINpNt2d;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public p778zm.AAnYcst mSavedCard;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: net.one97.paytm.savedPaymentItem.LNd998w$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w eszJ2B0a(p778zm.AAnYcst savedCard, GAJbYy ijrSavedCard) {
            Intrinsics.checkNotNullParameter(savedCard, "savedCard");
            Intrinsics.checkNotNullParameter(ijrSavedCard, "ijrSavedCard");
            LNd998w lNd998w = new LNd998w();
            Bundle bundle = new Bundle();
            bundle.putSerializable("saved_card_key", savedCard);
            lNd998w.setArguments(bundle);
            LNd998w.xINpNt2d = ijrSavedCard;
            return lNd998w;
        }

        public Companion() {
        }
    }

    public static final LNd998w dxmdhl6(p778zm.AAnYcst aAnYcst, GAJbYy gAJbYy) {
        return INSTANCE.eszJ2B0a(aAnYcst, gAJbYy);
    }

    public static final void oXxpXY(LNd998w lNd998w, View view) {
        String string = StringsKt.trim((CharSequence) ((EditText) lNd998w.getMView().findViewById(R.id.etCvv)).getText().toString()).toString();
        p778zm.AAnYcst aAnYcst = lNd998w.mSavedCard;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSavedCard");
            aAnYcst = null;
        }
        lNd998w.oBgel(aAnYcst, string);
    }

    @Override // net.one97.paytm.savedPaymentItem.MY3jR
    public int getLayoutId() {
        return R.layout.saved_card_cvv_bottom_sheet;
    }

    @Override // net.one97.paytm.savedPaymentItem.MY3jR
    public void initView() {
        String credit_card;
        p778zm.AAnYcst aAnYcst = this.mSavedCard;
        p778zm.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSavedCard");
            aAnYcst = null;
        }
        if (Intrinsics.areEqual(aAnYcst.getMPaymentmode(), "DC")) {
            p778zm.AAnYcst aAnYcst3 = this.mSavedCard;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSavedCard");
                aAnYcst3 = null;
            }
            credit_card = aAnYcst3.getDEBIT_CARD();
        } else {
            p778zm.AAnYcst aAnYcst4 = this.mSavedCard;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSavedCard");
                aAnYcst4 = null;
            }
            credit_card = aAnYcst4.getCREDIT_CARD();
        }
        p778zm.AAnYcst aAnYcst5 = this.mSavedCard;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSavedCard");
            aAnYcst5 = null;
        }
        String card_xxx = aAnYcst5.getCARD_XXX();
        p778zm.AAnYcst aAnYcst6 = this.mSavedCard;
        if (aAnYcst6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSavedCard");
            aAnYcst6 = null;
        }
        String str = credit_card + " " + card_xxx + " " + aAnYcst6.getMCardlastdigit();
        TextView textView = (TextView) getMView().findViewById(R.id.txv_enter_cvv_msg);
        if (textView != null) {
            textView.setText(getString(R.string.enter_cvv_for, str));
        }
        TextView textView2 = (TextView) getMView().findViewById(R.id.proceedText);
        if (textView2 != null) {
            textView2.setText(getString(R.string.proceed));
        }
        ((EditText) getMView().findViewById(R.id.etCvv)).setFocusable(true);
        EditText editText = (EditText) getMView().findViewById(R.id.etCvv);
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        editText.setTextColor(xbU7b.eszJ2B0a(contextRequireContext, R.attr.textNeutralStrong, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), R.color.color_1d252d)));
        p778zm.AAnYcst aAnYcst7 = this.mSavedCard;
        if (aAnYcst7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSavedCard");
        } else {
            aAnYcst2 = aAnYcst7;
        }
        if (StringsKt.equals(aAnYcst2.getMCardtype(), "Amex", true)) {
            ((EditText) getMView().findViewById(R.id.etCvv)).setFilters(new InputFilter[]{new InputFilter.LengthFilter(4)});
        } else {
            ((EditText) getMView().findViewById(R.id.etCvv)).setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
        }
        ((EditText) getMView().findViewById(R.id.etCvv)).requestFocus();
        ((EditText) getMView().findViewById(R.id.etCvv)).addTextChangedListener(new AAnYcst());
        ((ConstraintLayout) getMView().findViewById(R.id.btnProceed)).setOnClickListener(new View.OnClickListener() { // from class: ym.RNKsLmd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LNd998w.oXxpXY(this.njNibPNp, view);
            }
        });
    }

    public final void oBgel(p778zm.AAnYcst savedCard, String cvv) {
        if (((EditText) getMView().findViewById(R.id.etCvv)).getVisibility() != 0) {
            ((EditText) getMView().findViewById(R.id.etCvv)).setText("");
        } else if (StringsKt.equals(savedCard.getMCardtype(), "Amex", true)) {
            if (cvv.length() != 4) {
                ((TextView) getMView().findViewById(R.id.txtErrMsg)).setVisibility(0);
                return;
            }
        } else if (cvv.length() != 3) {
            ((TextView) getMView().findViewById(R.id.txtErrMsg)).setVisibility(0);
            return;
        }
        zECWbFJ();
        GAJbYy gAJbYy = xINpNt2d;
        if (gAJbYy != null) {
            p778zm.AAnYcst aAnYcst = this.mSavedCard;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSavedCard");
                aAnYcst = null;
            }
            gAJbYy.e6J7pX(aAnYcst, cvv);
        }
    }

    @Override // net.one97.paytm.savedPaymentItem.MY3jR, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("saved_card_key") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.savedPaymentItem.model.response.SavedCard");
        this.mSavedCard = (p778zm.AAnYcst) serializable;
    }

    public final void startAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("Payments-Loader.json");
        lottieAnimationView.setRepeatCount(100);
        lottieAnimationView.playAnimation();
    }

    public final void tGEOvI2(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.pauseAnimation();
    }

    public final void zECWbFJ() {
        if (!isAdded() || getContext() == null) {
            return;
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading);
        if (lottieAnimationView != null) {
            startAnimation(lottieAnimationView);
        }
        TextView textView = (TextView) getMView().findViewById(R.id.proceedText);
        if (textView != null) {
            textView.setText("");
            textView.setBackgroundResource(R.drawable.native_button_onloading);
            textView.setEnabled(false);
            textView.setClickable(false);
        }
        setCancelable(false);
    }

    public final void zQo6G() {
        if (!isAdded() || getContext() == null) {
            return;
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getMView().findViewById(R.id.ltv_loading);
        if (lottieAnimationView != null) {
            tGEOvI2(lottieAnimationView);
        }
        TextView textView = (TextView) getMView().findViewById(R.id.proceedText);
        if (textView != null) {
            textView.setBackgroundResource(R.drawable.nativesdk_button_click);
            textView.setText(getString(R.string.proceed));
            textView.setEnabled(true);
            textView.setClickable(true);
        }
        setCancelable(true);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextView) LNd998w.this.getMView().findViewById(R.id.txtErrMsg)).setVisibility(8);
            ((TextView) LNd998w.this.getMView().findViewById(R.id.proceedText)).setText(LNd998w.this.getString(R.string.proceed));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
