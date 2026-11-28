package net.one97.paytm.oauth.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.utils.ZKBAd;
import net.one97.paytm.oauth.view.OtpView;
import net.one97.storefront.utils.GAUtil;
import p261ig.AXWzg4r;
import p261ig.VVpVRy;
import p385mg.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001OB'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001e\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010 J'\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010 J!\u0010/\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,2\b\u0010.\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100R*\u00106\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010201j\n\u0012\u0006\u0012\u0004\u0018\u000102`38\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010F\u001a\u0004\u0018\u00010?8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lnet/one97/paytm/oauth/view/OtpView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/text/TextWatcher;", "Landroid/view/View$OnKeyListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "otp", "", "setOtp", "(Ljava/lang/String;)V", "getOtp", "()Ljava/lang/String;", "Landroid/text/Editable;", "s", "afterTextChanged", "(Landroid/text/Editable;)V", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "uTIfLNK0", "()V", "Landroid/view/View;", "v", "keyCode", "Landroid/view/KeyEvent;", GAUtil.EVENT, "", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", "mTWLV", "(Landroid/util/AttributeSet;)V", "q1ORKN", "Landroid/widget/EditText;", "passcodeView", "previousPasscodeView", "yxejkub", "(Landroid/widget/EditText;Landroid/widget/EditText;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/oauth/view/OTPPasteEditText;", "Lkotlin/collections/ArrayList;", "njNibPNp", "Ljava/util/ArrayList;", "otpEditViewsArr", "Lnet/one97/paytm/oauth/view/OtpView$MY3jR;", "vo5p9AUA", "Lnet/one97/paytm/oauth/view/OtpView$MY3jR;", "getOtpTextChangeListener", "()Lnet/one97/paytm/oauth/view/OtpView$MY3jR;", "setOtpTextChangeListener", "(Lnet/one97/paytm/oauth/view/OtpView$MY3jR;)V", "otpTextChangeListener", "Lmg/N1vNRFSd;", "gmzPK", "Lmg/N1vNRFSd;", "getBinding$oauth_release", "()Lmg/N1vNRFSd;", "setBinding$oauth_release", "(Lmg/N1vNRFSd;)V", "binding", "Landroid/view/View$OnFocusChangeListener;", "zYD7SXW6", "Landroid/view/View$OnFocusChangeListener;", "focusChangeListener", "Lnet/one97/paytm/oauth/view/OTPPasteEditText$MY3jR;", "xINpNt2d", "Lnet/one97/paytm/oauth/view/OTPPasteEditText$MY3jR;", "otpListener", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OtpView extends ConstraintLayout implements TextWatcher, View.OnKeyListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public N1vNRFSd binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ArrayList otpEditViewsArr;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public MY3jR otpTextChangeListener;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final OTPPasteEditText.MY3jR otpListener;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final View.OnFocusChangeListener focusChangeListener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(Editable editable, boolean z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OtpView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void rJCQt16(OtpView otpView, String str) {
        ArrayList<OTPPasteEditText> arrayList = otpView.otpEditViewsArr;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
            arrayList = null;
        }
        int i10 = 0;
        for (OTPPasteEditText oTPPasteEditText : arrayList) {
            int i11 = i10 + 1;
            if (oTPPasteEditText != null) {
                oTPPasteEditText.setText(String.valueOf(str.charAt(i10)));
            }
            i10 = i11;
        }
    }

    public static final void uYRSwDm(View view, boolean z10) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.EditText");
        EditText editText = (EditText) view;
        editText.setTextColor(z10 ? RFQ3AA8.eLbhX59K(editText.getContext(), VVpVRy.color_00b9f5) : RFQ3AA8.eLbhX59K(editText.getContext(), VVpVRy.color_002e6e));
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(s10, "s");
        ArrayList arrayList = this.otpEditViewsArr;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
            arrayList = null;
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (true) {
            if (!it2.hasNext()) {
                z10 = true;
                break;
            }
            OTPPasteEditText oTPPasteEditText = (OTPPasteEditText) it2.next();
            if (TextUtils.isEmpty(String.valueOf(oTPPasteEditText != null ? oTPPasteEditText.getText() : null))) {
                z10 = false;
                break;
            }
        }
        q1ORKN();
        MY3jR mY3jR = this.otpTextChangeListener;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(s10, z10);
        }
    }

    /* JADX INFO: renamed from: getBinding$oauth_release, reason: from getter */
    public final N1vNRFSd getBinding() {
        return this.binding;
    }

    public final String getOtp() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = this.otpEditViewsArr;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
            arrayList = null;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList2 = this.otpEditViewsArr;
            if (arrayList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
                arrayList2 = null;
            }
            OTPPasteEditText oTPPasteEditText = (OTPPasteEditText) arrayList2.get(i10);
            sb2.append((CharSequence) (oTPPasteEditText != null ? oTPPasteEditText.getText() : null));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public final MY3jR getOtpTextChangeListener() {
        return this.otpTextChangeListener;
    }

    public final void mTWLV(AttributeSet attrs) {
        boolean z10;
        boolean z11 = true;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AXWzg4r.OtpView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            boolean z12 = typedArrayObtainStyledAttributes.getBoolean(AXWzg4r.OtpView_enableFields, true);
            boolean z13 = typedArrayObtainStyledAttributes.getBoolean(AXWzg4r.OtpView_enableTransformation, true);
            typedArrayObtainStyledAttributes.recycle();
            z10 = z13;
            z11 = z12;
        } else {
            z10 = true;
        }
        N1vNRFSd n1vNRFSd = this.binding;
        ArrayList arrayList = null;
        this.otpEditViewsArr = CollectionsKt.arrayListOf(n1vNRFSd != null ? n1vNRFSd.vo5p9AUA : null, n1vNRFSd != null ? n1vNRFSd.gmzPK : null, n1vNRFSd != null ? n1vNRFSd.zYD7SXW6 : null, n1vNRFSd != null ? n1vNRFSd.xINpNt2d : null, n1vNRFSd != null ? n1vNRFSd.fdmP9GD : null, n1vNRFSd != null ? n1vNRFSd.vskcqLTQ : null);
        Ag.MY3jR mY3jR = new Ag.MY3jR();
        ArrayList arrayList2 = this.otpEditViewsArr;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
        } else {
            arrayList = arrayList2;
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            OTPPasteEditText oTPPasteEditText = (OTPPasteEditText) it2.next();
            if (z10 && oTPPasteEditText != null) {
                oTPPasteEditText.setTransformationMethod(mY3jR);
            }
            if (!z11 && oTPPasteEditText != null) {
                oTPPasteEditText.setEnabled(false);
            }
            if (oTPPasteEditText != null) {
                oTPPasteEditText.setOnFocusChangeListener(this.focusChangeListener);
            }
            if (oTPPasteEditText != null) {
                oTPPasteEditText.addTextChangedListener(this);
            }
            if (oTPPasteEditText != null) {
                oTPPasteEditText.setOnKeyListener(this);
            }
            if (oTPPasteEditText != null) {
                oTPPasteEditText.setOTPListner(this.otpListener);
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View v10, int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (keyCode != 67 || event.getAction() != 0) {
            return false;
        }
        ArrayList arrayList = this.otpEditViewsArr;
        OTPPasteEditText oTPPasteEditText = null;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
            arrayList = null;
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            OTPPasteEditText oTPPasteEditText2 = (OTPPasteEditText) it2.next();
            if (Intrinsics.areEqual(v10, oTPPasteEditText2)) {
                yxejkub(oTPPasteEditText2, oTPPasteEditText);
            }
            oTPPasteEditText = oTPPasteEditText2;
        }
        return true;
    }

    public final void q1ORKN() {
        ArrayList arrayList = this.otpEditViewsArr;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
            arrayList = null;
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            OTPPasteEditText oTPPasteEditText = (OTPPasteEditText) it2.next();
            if (TextUtils.isEmpty(String.valueOf(oTPPasteEditText != null ? oTPPasteEditText.getText() : null))) {
                if (oTPPasteEditText != null) {
                    oTPPasteEditText.requestFocus();
                    return;
                }
                return;
            }
        }
    }

    public final void setBinding$oauth_release(N1vNRFSd n1vNRFSd) {
        this.binding = n1vNRFSd;
    }

    public final void setOtp(String otp) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        ArrayList<OTPPasteEditText> arrayList = this.otpEditViewsArr;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
            arrayList = null;
        }
        int i10 = 0;
        for (OTPPasteEditText oTPPasteEditText : arrayList) {
            int i11 = i10 + 1;
            if (oTPPasteEditText != null) {
                oTPPasteEditText.setText(String.valueOf(otp.charAt(i10)));
            }
            i10 = i11;
        }
    }

    public final void setOtpTextChangeListener(MY3jR mY3jR) {
        this.otpTextChangeListener = mY3jR;
    }

    public final void uTIfLNK0() {
        ArrayList arrayList = this.otpEditViewsArr;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("otpEditViewsArr");
            arrayList = null;
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            OTPPasteEditText oTPPasteEditText = (OTPPasteEditText) it2.next();
            if (oTPPasteEditText != null) {
                oTPPasteEditText.setText("");
            }
        }
    }

    public final void yxejkub(EditText passcodeView, EditText previousPasscodeView) {
        if (!TextUtils.isEmpty(passcodeView.getText().toString())) {
            passcodeView.setText("");
            return;
        }
        if (previousPasscodeView != null) {
            previousPasscodeView.setText("");
        }
        if (previousPasscodeView != null) {
            previousPasscodeView.setEnabled(true);
        }
        if (previousPasscodeView != null) {
            previousPasscodeView.requestFocus();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OtpView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ OtpView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtpView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        N1vNRFSd n1vNRFSdELbhX59K = N1vNRFSd.eLbhX59K(LayoutInflater.from(context), this, false);
        this.binding = n1vNRFSdELbhX59K;
        LinearLayout root = n1vNRFSdELbhX59K != null ? n1vNRFSdELbhX59K.getRoot() : null;
        if (root != null) {
            root.setId(View.generateViewId());
        }
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        addView(root);
        rfq3aa8.mTWLV(this);
        if (root != null) {
            ZKBAd.eLbhX59K(rfq3aa8, root, this);
        }
        mTWLV(attributeSet);
        this.focusChangeListener = new View.OnFocusChangeListener() { // from class: Ag.N1vNRFSd
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                OtpView.uYRSwDm(view, z10);
            }
        };
        this.otpListener = new OTPPasteEditText.MY3jR() { // from class: Ag.XbU7b
            @Override // net.one97.paytm.oauth.view.OTPPasteEditText.MY3jR
            public final void eszJ2B0a(String str) {
                OtpView.rJCQt16(this.eszJ2B0a, str);
            }
        };
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s10, int start, int before, int count) {
    }
}
