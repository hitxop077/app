package net.one97.paytm.oauth.view;

import Ac.RFQ3AA8;
import Ag.AAnYcst;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.autofill.AutofillValue;
import android.widget.TextView;
import com.appsflyer.AdRevenueScheme;
import com.google.android.material.textfield.TextInputEditText;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.ZnYtB8l;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import p261ig.U080F;
import p475pg.Country;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001DB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010!\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001eH\u0017¢\u0006\u0004\b&\u0010 J\u000f\u0010'\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010\u0017R\u0016\u0010*\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000f0+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u0002030@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lnet/one97/paytm/oauth/view/InternationalMobileNumberEditText;", "Lcom/google/android/material/textfield/TextInputEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isSuggestionsEnabled", "()Z", "Landroid/view/MotionEvent;", GAUtil.EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lpg/GU39Hcg;", "getSelectedCountry", "()Lpg/GU39Hcg;", AdRevenueScheme.COUNTRY, "", "setSelectedCountry", "(Lpg/GU39Hcg;)V", "setErrorBackground$oauth_release", "()V", "setErrorBackground", "Lnet/one97/paytm/oauth/view/InternationalMobileNumberEditText$MY3jR;", "textChangedListener", "setTextChangedListener$oauth_release", "(Lnet/one97/paytm/oauth/view/InternationalMobileNumberEditText$MY3jR;)V", "setTextChangedListener", "", "getMaximumLength$oauth_release", "()I", "getMaximumLength", "Landroid/view/autofill/AutofillValue;", "value", "autofill", "(Landroid/view/autofill/AutofillValue;)V", "getAutofillType", "aXYSYCVY", "njNibPNp", "Lpg/GU39Hcg;", "selectedCountry", "Ljava/util/ArrayList;", "vo5p9AUA", "Ljava/util/ArrayList;", "countryList", "", "gmzPK", "J", "mLastClickTime", "", "zYD7SXW6", "Ljava/lang/String;", Item.KEY_TAG, "xINpNt2d", "I", "maximumTextLength", "fdmP9GD", "Z", "isErrorShown", "vskcqLTQ", "Landroid/util/AttributeSet;", "attrSet", "", "pz7TsV", "Ljava/util/Map;", "delimitersMap", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InternationalMobileNumberEditText extends TextInputEditText {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isErrorShown;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public long mLastClickTime;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Country selectedCountry;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Map delimitersMap;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList countryList;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public AttributeSet attrSet;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int maximumTextLength;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final String tag;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InternationalMobileNumberEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.selectedCountry = AAnYcst.eszJ2B0a();
        this.countryList = new ArrayList();
        this.tag = "IntMobileNoEditText";
        this.delimitersMap = MapsKt.mapOf(TuplesKt.to(1, "("), TuplesKt.to(2, " "), TuplesKt.to(3, RFQ3AA8.GTM_CONSTANTS_SEPERATER));
        this.attrSet = attributeSet;
    }

    public final void aXYSYCVY() {
        try {
            Field declaredField = TextView.class.getDeclaredField("mEditor");
            declaredField.setAccessible(true);
            Class.forName("android.widget.Editor").getDeclaredField("mInsertionControllerEnabled").set(declaredField.get(this), Boolean.FALSE);
        } catch (Exception e10) {
            e10.toString();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void autofill(AutofillValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super.autofill(value);
        if (Build.VERSION.SDK_INT >= 26) {
            String string = value.getTextValue().toString();
            List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{" "}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty() && StringsKt.contains$default((CharSequence) listSplit$default.get(0), (CharSequence) XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
                string = StringsKt.replace$default(string, (String) listSplit$default.get(0), "", false, 4, (Object) null);
            }
            setText(string);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int getAutofillType() {
        return 0;
    }

    /* JADX INFO: renamed from: getMaximumLength$oauth_release, reason: from getter */
    public final int getMaximumTextLength() {
        return this.maximumTextLength;
    }

    public final Country getSelectedCountry() {
        return this.selectedCountry;
    }

    @Override // android.widget.TextView
    public boolean isSuggestionsEnabled() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (SystemClock.elapsedRealtime() - this.mLastClickTime < 1000) {
            OAuthUtils.hOK23P5(this);
            return false;
        }
        this.mLastClickTime = SystemClock.elapsedRealtime();
        if (event.getAction() == 0) {
            aXYSYCVY();
        }
        return super.onTouchEvent(event);
    }

    public final void setErrorBackground$oauth_release() {
        this.isErrorShown = true;
        setBackground(getContext().getDrawable(U080F.red_rounded_corner));
    }

    public final void setSelectedCountry(Country country) {
        Intrinsics.checkNotNullParameter(country, "country");
        this.selectedCountry = country;
        ZnYtB8l.eszJ2B0a.rjljd6i(country.getIsdCode());
    }

    public final void setTextChangedListener$oauth_release(MY3jR textChangedListener) {
        Intrinsics.checkNotNullParameter(textChangedListener, "textChangedListener");
    }
}
