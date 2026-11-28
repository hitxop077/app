package net.one97.paytm.moneytransfer.eas.viewmodel;

import Vn.PYiNAdIe;
import Yc.XbU7b;
import android.app.Application;
import android.content.Context;
import android.os.CountDownTimer;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ZKBAd;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.U080F;
import net.one97.paytm.moneytransfer.VI3TfJlk;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.AlertBottomSheetButton;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.EasAlertBottomSheetUiModel;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.MetaData;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.StripData;
import net.one97.paytm.pluginupi.common.model.transaction.BottomSheetData;
import net.one97.paytm.pluginupi.common.model.transaction.CombinationBottomSheetButton;
import net.one97.paytm.pluginupi.common.model.transaction.Meta;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\b0\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u0012JI\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b0 ¢\u0006\u0004\b$\u0010%J)\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\b2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u0004\u0018\u00010\u00062\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100R*\u00104\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\b0\u0014018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00060<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/viewmodel/AlertBottomSheetViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "instrumentIdentier", "", "vY04b", "(Ljava/lang/String;)Z", "", "wsnPLH", "(Ljava/lang/String;)V", "", "mdZSo", "()Ljava/lang/Long;", "pYrsb", "()V", "Landroidx/lifecycle/ZKBAd;", "Lkotlin/Pair;", "n40GqHTQ", "()Landroidx/lifecycle/ZKBAd;", "milliseconds", "hk3cm", "(J)V", "p5ixf7A", "Landroid/content/Context;", "context", "input", SFConstants.UPI_LITE_BALANCE, "enteredAmount", "Lkotlin/Function1;", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/AlertBottomSheetButton;", "onClickListener", "Landroid/text/SpannableStringBuilder;", "i8UtiT", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder;", "Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;", "apiData", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/EasAlertBottomSheetUiModel;", "pRC4y", "(Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/EasAlertBottomSheetUiModel;", "vZ7b2", "(Lnet/one97/paytm/pluginupi/common/model/transaction/BottomSheetData;)Z", "", "pos", "ueK9oLv", "(I)Ljava/lang/String;", "Landroidx/lifecycle/AfGFIA;", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "coolOffTimerLiveData", "Landroid/os/CountDownTimer;", "vo5p9AUA", "Landroid/os/CountDownTimer;", "coolOffTimer", "gmzPK", "Ljava/lang/Long;", "alertBottomSheetStartTime", "", "zYD7SXW6", "Ljava/util/List;", "bottomSheetShownInstrumentList", "xINpNt2d", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlertBottomSheetViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Long alertBottomSheetStartTime;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AfGFIA coolOffTimerLiveData;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public CountDownTimer coolOffTimer;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public List bottomSheetShownInstrumentList;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;
    public static final String vskcqLTQ = "AlertViewModel";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ClickableSpan {
        public final /* synthetic */ AlertBottomSheetButton gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;

        public AAnYcst(String str, Function1 function1, AlertBottomSheetButton alertBottomSheetButton) {
            this.njNibPNp = str;
            this.vo5p9AUA = function1;
            this.gmzPK = alertBottomSheetButton;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View textView) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            AlertBottomSheetViewModel.INSTANCE.eLbhX59K(this.njNibPNp + " span clicked");
            this.vo5p9AUA.invoke(this.gmzPK);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.viewmodel.AlertBottomSheetViewModel$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return AlertBottomSheetViewModel.vskcqLTQ;
        }

        public final void eLbhX59K(String str) {
            aXYSYCVY();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends CountDownTimer {
        public final /* synthetic */ Pair aXYSYCVY;
        public final /* synthetic */ AlertBottomSheetViewModel eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, AlertBottomSheetViewModel alertBottomSheetViewModel, Pair pair) {
            super(j10, 1000L);
            this.eszJ2B0a = alertBottomSheetViewModel;
            this.aXYSYCVY = pair;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            AlertBottomSheetViewModel.INSTANCE.eLbhX59K("ticking -> onFinish()");
            this.eszJ2B0a.coolOffTimerLiveData.setValue(this.aXYSYCVY);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long hours = timeUnit.toHours(j10);
            long j11 = 60;
            long minutes = timeUnit.toMinutes(j10) % j11;
            long seconds = timeUnit.toSeconds(j10) % j11;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.ENGLISH, "%02d h : %02d m : %02d s", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.eszJ2B0a.coolOffTimerLiveData.setValue(new Pair(str, Boolean.FALSE));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertBottomSheetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.coolOffTimerLiveData = new AfGFIA();
        this.bottomSheetShownInstrumentList = new ArrayList();
    }

    public final void hk3cm(long milliseconds) {
        Pair pair = new Pair("00 h : 00 m : 00 s", Boolean.TRUE);
        if (milliseconds <= 0) {
            this.coolOffTimerLiveData.setValue(pair);
        } else {
            this.coolOffTimer = new RFQ3AA8(milliseconds, this, pair).start();
        }
    }

    public final SpannableStringBuilder i8UtiT(Context context, String input, String balance, String enteredAmount, Function1 onClickListener) {
        int iIndexOf$default;
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Object objM429constructorimpl3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        if (input == null || StringsKt.isBlank(input)) {
            return null;
        }
        Regex regex = new Regex("<balance>");
        Regex regex2 = new Regex("<entered_amount>");
        Regex regex3 = new Regex("<inlineCta>(?:\\s*<action>(.*?)</action>)?(?:\\s*<deeplink>(.*?)</deeplink>)?(?:\\s*<label>(.*?)</label>)?\\s*</inlineCta>");
        StringBuilder sb2 = new StringBuilder(regex2.replace(regex.replace(input, balance == null ? "--" : balance), enteredAmount != null ? enteredAmount : "--"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 1;
        for (MatchResult matchResultFind$default = Regex.find$default(regex3, sb2, 0, 2, null); matchResultFind$default != null; matchResultFind$default = regex3.find(sb2, matchResultFind$default.getRange().getFirst())) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MatchGroup matchGroup = matchResultFind$default.getGroups().get(1);
                objM429constructorimpl = Result.m429constructorimpl(matchGroup != null ? matchGroup.getValue() : null);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            String str = (String) objM429constructorimpl;
            try {
                MatchGroup matchGroup2 = matchResultFind$default.getGroups().get(2);
                objM429constructorimpl2 = Result.m429constructorimpl(matchGroup2 != null ? matchGroup2.getValue() : null);
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = null;
            }
            String str2 = (String) objM429constructorimpl2;
            try {
                MatchGroup matchGroup3 = matchResultFind$default.getGroups().get(3);
                objM429constructorimpl3 = Result.m429constructorimpl(matchGroup3 != null ? matchGroup3.getValue() : null);
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl3 = Result.m429constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl3)) {
                objM429constructorimpl3 = null;
            }
            String str3 = (String) objM429constructorimpl3;
            if (str3 == null || StringsKt.isBlank(str3)) {
                sb2.replace(matchResultFind$default.getRange().getFirst(), matchResultFind$default.getRange().getLast() + 1, "");
            } else {
                String str4 = "PAYTMBUTTON_" + i10;
                linkedHashMap.put(str4, new AlertBottomSheetButton(str3, null, str, str2, null, 18, null));
                sb2.replace(matchResultFind$default.getRange().getFirst(), matchResultFind$default.getRange().getLast() + 1, str4);
            }
            i10++;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wavr5b6k.AAnYcst.eszJ2B0a(sb2.toString(), 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str5 = (String) entry.getKey();
            AlertBottomSheetButton alertBottomSheetButton = (AlertBottomSheetButton) entry.getValue();
            String text = alertBottomSheetButton.getText();
            if (text != null && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) spannableStringBuilder, str5, 0, false, 6, (Object) null)) != -1) {
                spannableStringBuilder.replace(iIndexOf$default, str5.length() + iIndexOf$default, (CharSequence) text);
                int length = text.length() + iIndexOf$default;
                AAnYcst aAnYcst = new AAnYcst(text, onClickListener, alertBottomSheetButton);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(XbU7b.eszJ2B0a.eszJ2B0a(context, U080F.textPrimaryStrong, fc6oya3h.RFQ3AA8.eLbhX59K(context, VI3TfJlk.color_00b8f5)));
                spannableStringBuilder.setSpan(aAnYcst, iIndexOf$default, length, 33);
                spannableStringBuilder.setSpan(new StyleSpan(1), iIndexOf$default, length, 33);
                spannableStringBuilder.setSpan(foregroundColorSpan, iIndexOf$default, length, 33);
            }
        }
        return spannableStringBuilder;
    }

    public final Long mdZSo() {
        Long l10 = this.alertBottomSheetStartTime;
        this.alertBottomSheetStartTime = null;
        return l10;
    }

    public final ZKBAd n40GqHTQ() {
        return this.coolOffTimerLiveData;
    }

    public final void p5ixf7A() {
        CountDownTimer countDownTimer = this.coolOffTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final EasAlertBottomSheetUiModel pRC4y(BottomSheetData apiData, String balance, String enteredAmount) {
        StripData stripData;
        String coolOffTime;
        String text;
        String style;
        String stripType;
        We.AAnYcst aAnYcst;
        We.AAnYcst aAnYcst2;
        Intrinsics.checkNotNullParameter(apiData, "apiData");
        String stripText = apiData.getStripText();
        Long longOrNull = null;
        if (stripText == null || stripText.length() == 0 || (stripType = apiData.getStripType()) == null || stripType.length() == 0) {
            stripData = null;
        } else {
            String stripText2 = apiData.getStripText();
            String stripType2 = apiData.getStripType();
            if (Intrinsics.areEqual(stripType2, "IMP_UPDATE")) {
                aAnYcst2 = We.AAnYcst.YELLOW;
            } else {
                if (Intrinsics.areEqual(stripType2, Constants.KEY_VERTICAL_NAME)) {
                    aAnYcst2 = We.AAnYcst.BLUE;
                } else {
                    aAnYcst = null;
                }
                stripData = new StripData(stripText2, aAnYcst, null, 4, null);
            }
            aAnYcst = aAnYcst2;
            stripData = new StripData(stripText2, aAnYcst, null, 4, null);
        }
        ArrayList arrayList = new ArrayList();
        List<CombinationBottomSheetButton> btnCtas = apiData.getBtnCtas();
        if (btnCtas != null && !btnCtas.isEmpty()) {
            for (CombinationBottomSheetButton combinationBottomSheetButton : apiData.getBtnCtas()) {
                if (combinationBottomSheetButton != null && (text = combinationBottomSheetButton.getText()) != null && !StringsKt.isBlank(text) && (style = combinationBottomSheetButton.getStyle()) != null && style.length() != 0) {
                    String text2 = combinationBottomSheetButton.getText();
                    String action = combinationBottomSheetButton.getAction();
                    String deeplink = combinationBottomSheetButton.getDeeplink();
                    String style2 = combinationBottomSheetButton.getStyle();
                    Meta meta = apiData.getMeta();
                    arrayList.add(new AlertBottomSheetButton(text2, style2, action, deeplink, meta != null ? meta.getUpiMaxLimit() : null));
                }
            }
        }
        boolean z10 = stripData != null;
        String heading = apiData.getHeading();
        String msg = apiData.getMsg();
        boolean zVZ7b2 = vZ7b2(apiData);
        Meta meta2 = apiData.getMeta();
        if (meta2 != null && (coolOffTime = meta2.getCoolOffTime()) != null) {
            longOrNull = StringsKt.toLongOrNull(coolOffTime);
        }
        return new EasAlertBottomSheetUiModel(stripData, z10, heading, msg, arrayList, zVZ7b2, longOrNull, true, new MetaData(balance, enteredAmount));
    }

    public final void pYrsb() {
        this.alertBottomSheetStartTime = Long.valueOf(System.currentTimeMillis());
    }

    public final String ueK9oLv(int pos) {
        if (pos == 1) {
            return PYiNAdIe.eszJ2B0a.tVt9Yix();
        }
        if (pos == 2) {
            return PYiNAdIe.eszJ2B0a.oHHcL();
        }
        if (pos == 3) {
            return PYiNAdIe.eszJ2B0a.vIaZdz1z();
        }
        if (pos != 99) {
            return null;
        }
        return PYiNAdIe.eszJ2B0a.jVDeB0();
    }

    public final boolean vY04b(String instrumentIdentier) {
        Intrinsics.checkNotNullParameter(instrumentIdentier, "instrumentIdentier");
        return this.bottomSheetShownInstrumentList.contains(instrumentIdentier);
    }

    public final boolean vZ7b2(BottomSheetData apiData) {
        String coolOffTime;
        Intrinsics.checkNotNullParameter(apiData, "apiData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Meta meta = apiData.getMeta();
        Long longOrNull = (meta == null || (coolOffTime = meta.getCoolOffTime()) == null) ? null : StringsKt.toLongOrNull(coolOffTime);
        return Intrinsics.areEqual(apiData.getType(), "COOL_OFF_TIMER") && longOrNull != null && (longOrNull.longValue() * ((long) 1000)) - jCurrentTimeMillis > 0;
    }

    public final void wsnPLH(String instrumentIdentier) {
        Intrinsics.checkNotNullParameter(instrumentIdentier, "instrumentIdentier");
        this.bottomSheetShownInstrumentList.add(instrumentIdentier);
    }
}
