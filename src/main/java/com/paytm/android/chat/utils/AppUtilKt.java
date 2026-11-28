package com.paytm.android.chat.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.content.FileProvider;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.bean.UserMetaData;
import com.paytm.android.chat.bean.jsonbean.AdminMessageBean;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.view.MenuItem;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.chat.ChatCommunicatorImpl;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AppUtilKt {
    public static final Gson eszJ2B0a = new Gson();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.utils.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppUtilKt.rrOpSI();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.utils.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppUtilKt.m7KrVcu();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Bitmap bitmap, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$context, this.$bitmap, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            long jEszJ2B0a = SFMiYa.eszJ2B0a();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strSubstring = string.substring(0, 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str = "/" + jEszJ2B0a + "_" + strSubstring + "_image.jpg";
            Context context = this.$context;
            Bitmap bitmap = this.$bitmap;
            try {
                Result.Companion companion = Result.INSTANCE;
                FilesKt.deleteRecursively(new File(context.getCacheDir(), "paytmchat/splitsharing"));
                File file = new File(context.getCacheDir(), "paytmchat/splitsharing");
                file.mkdirs();
                FileOutputStream fileOutputStream = new FileOutputStream(file + str);
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                fileOutputStream.close();
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            File file2 = new File(new File(this.$context.getCacheDir(), "paytmchat/splitsharing"), str);
            Context context2 = this.$context;
            return FileProvider.oZ7qYn(context2, context2.getPackageName() + ".provider", file2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Uri> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppUtilKt.pXVfQS(null, null, null, this);
        }
    }

    public static final boolean aNB31q(boolean z10, String str, String customType) {
        Intrinsics.checkNotNullParameter(customType, "customType");
        if (Intrinsics.areEqual(customType, "UPI_REQUEST")) {
            return true;
        }
        Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
        if (z10) {
            return intOrNull == null || intOrNull.intValue() == 1 || intOrNull.intValue() == 3;
        }
        if (intOrNull == null) {
            return Intrinsics.areEqual(customType, "UPI_RESPONSE");
        }
        return intOrNull.intValue() == 2 || intOrNull.intValue() == 3;
    }

    public static final void akPTh9t(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        htsFy(context, null, 2, null);
    }

    public static final boolean baBvqf(long j10, Integer num) {
        boolean z10 = num != null && num.intValue() == 2;
        boolean zUTIfLNK0 = N2.MY3jR.eszJ2B0a().eTQUrp().uTIfLNK0("pending_card_to_failure_card");
        com.paytm.android.chat.data.MY3jR mY3jREImdmIyv = N2.MY3jR.eszJ2B0a().eImdmIyv();
        if (z10 && zUTIfLNK0) {
            boolean zAreEqual = Intrinsics.areEqual(mY3jREImdmIyv.wtGiK9b().getEnabled(), Boolean.TRUE);
            long jEszJ2B0a = SFMiYa.eszJ2B0a();
            Long ttl = mY3jREImdmIyv.wtGiK9b().getTtl();
            long millis = j10 + TimeUnit.SECONDS.toMillis(ttl != null ? ttl.longValue() : 0L);
            if (zAreEqual && jEszJ2B0a > millis) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r1.equals("jpeg") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1.equals("docx") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if (r1.equals("ppt") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        return com.paytm.android.chat.AXWzg4r.chat_icon_file_ppt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
    
        if (r1.equals("jpg") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005d, code lost:
    
        return com.paytm.android.chat.AXWzg4r.chat_icon_file_jpg;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        if (r1.equals("doc") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0069, code lost:
    
        return com.paytm.android.chat.AXWzg4r.chat_icon_file_doc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1.equals("pptx") == false) goto L41;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int bsO5Vo(java.lang.String r1) {
        /*
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r1 = com.paytm.android.chat.utils.XR9Xco.eszJ2B0a(r1)
            if (r1 == 0) goto L6a
            int r0 = r1.hashCode()
            switch(r0) {
                case 99640: goto L5e;
                case 105441: goto L52;
                case 108272: goto L46;
                case 110834: goto L3a;
                case 111220: goto L2e;
                case 3088960: goto L25;
                case 3268712: goto L1c;
                case 3447940: goto L13;
                default: goto L12;
            }
        L12:
            goto L6a
        L13:
            java.lang.String r0 = "pptx"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L37
            goto L6a
        L1c:
            java.lang.String r0 = "jpeg"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5b
            goto L6a
        L25:
            java.lang.String r0 = "docx"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L67
            goto L6a
        L2e:
            java.lang.String r0 = "ppt"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L37
            goto L6a
        L37:
            int r1 = com.paytm.android.chat.AXWzg4r.chat_icon_file_ppt
            return r1
        L3a:
            java.lang.String r0 = "pdf"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L43
            goto L6a
        L43:
            int r1 = com.paytm.android.chat.AXWzg4r.chat_icon_file_pdf
            return r1
        L46:
            java.lang.String r0 = "mp3"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4f
            goto L6a
        L4f:
            int r1 = com.paytm.android.chat.AXWzg4r.chat_ic_local_audio_thumbnail_default
            return r1
        L52:
            java.lang.String r0 = "jpg"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5b
            goto L6a
        L5b:
            int r1 = com.paytm.android.chat.AXWzg4r.chat_icon_file_jpg
            return r1
        L5e:
            java.lang.String r0 = "doc"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L67
            goto L6a
        L67:
            int r1 = com.paytm.android.chat.AXWzg4r.chat_icon_file_doc
            return r1
        L6a:
            int r1 = com.paytm.android.chat.AXWzg4r.chat_efp__ic_file
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.utils.AppUtilKt.bsO5Vo(java.lang.String):int");
    }

    public static final String bzHsCEa(long j10, String at2, String yesterday, String on2) {
        Intrinsics.checkNotNullParameter(at2, "at");
        Intrinsics.checkNotNullParameter(yesterday, "yesterday");
        Intrinsics.checkNotNullParameter(on2, "on");
        if (NUIvmoc.uTIfLNK0(j10)) {
            return at2 + " " + NUIvmoc.ivfTYNl(j10);
        }
        if (NUIvmoc.uYRSwDm(j10)) {
            String lowerCase = yesterday.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return on2 + " " + ivfTYNl(j10);
    }

    public static final Rect c1pvtY(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Rect rect = new Rect();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        rect.left = i10;
        rect.top = iArr[1];
        rect.right = i10 + view.getWidth();
        rect.bottom = iArr[1] + view.getHeight();
        return rect;
    }

    public static /* synthetic */ boolean ceTXybVl(long j10, int i10, long j11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j11 = SFMiYa.eszJ2B0a();
        }
        return egsKh(j10, i10, j11);
    }

    public static final boolean d3penA(MPCMessagePreview mPCMessagePreview) {
        return com.paytm.android.chat.Bv3FS.gA0EO(mPCMessagePreview != null ? mPCMessagePreview.getPreviewText() : null) != null;
    }

    public static final U2.MY3jR dUI84(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        U2.MY3jR mY3jR = error instanceof U2.MY3jR ? (U2.MY3jR) error : null;
        if (mY3jR != null) {
            return mY3jR;
        }
        Throwable cause = error.getCause();
        if (cause instanceof U2.MY3jR) {
            return (U2.MY3jR) cause;
        }
        return null;
    }

    public static final void dhljW(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), com.paytm.android.chat.U080F.chat_shake);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(...)");
        view.startAnimation(animationLoadAnimation);
    }

    public static final Regex eImdmIyv() {
        return (Regex) eLbhX59K.getValue();
    }

    public static final MenuItem eTQUrp(List menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        if (menuItem.isEmpty()) {
            return null;
        }
        Iterator it2 = menuItem.iterator();
        while (it2.hasNext()) {
            MenuItem menuItem2 = (MenuItem) it2.next();
            List<MenuItem> items = menuItem2.getItems();
            if (items == null || items.isEmpty()) {
                return menuItem2;
            }
        }
        return null;
    }

    public static final boolean egsKh(long j10, int i10, long j11) {
        return j11 - j10 > TimeUnit.DAYS.toMillis((long) i10);
    }

    public static final boolean f4bPf() {
        Boolean bool = (Boolean) wZvYQ(null, new Function0() { // from class: com.paytm.android.chat.utils.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AppUtilKt.myMyVU());
            }
        }, 1, null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean fIz14cTt(String str) {
        return Pattern.compile("[`~!#$%^&*()+=|{}':;',\\[\\]<>/?~！①#￥%……&*（）——+|{}【】‘；：”“’。，、？]").matcher(str).find();
    }

    public static final AdminMessageBean fk0tr(String str, String str2, String str3, long j10, Long l10) {
        Object next;
        if (!StringsKt.equals("admin", str, true) || !StringsKt.equals("ADMM_TEXT", str2, true)) {
            return null;
        }
        AdminMessageBean adminMessageBean = new AdminMessageBean();
        adminMessageBean.rjljd6i(str3);
        ArrayList arrayListOZ7qYn = adminMessageBean.oZ7qYn();
        if (arrayListOZ7qYn != null) {
            Iterator it2 = arrayListOZ7qYn.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((AdminMessageBean.MY3jR) next).getUserId(), N2.MY3jR.eszJ2B0a().mK94T().getUserId()));
            AdminMessageBean.MY3jR mY3jR = (AdminMessageBean.MY3jR) next;
            if (mY3jR != null) {
                String title = mY3jR.getData().getTitle();
                if (title == null) {
                    title = "";
                }
                adminMessageBean.title = SpannableString.valueOf(title);
                String message = mY3jR.getData().getMessage();
                adminMessageBean.message = SpannableString.valueOf(message != null ? message : "");
                adminMessageBean.previewText = mY3jR.getPreviewText();
                adminMessageBean.messageId = String.valueOf(j10);
                adminMessageBean.time = l10 != null ? l10.longValue() : 0L;
            }
        }
        if (TextUtils.isEmpty(adminMessageBean.message)) {
            return null;
        }
        return adminMessageBean;
    }

    public static final String gA0EO(SubTitleDetails subTitleDetails) {
        String id2 = subTitleDetails instanceof SubTitleDetails.UpiId ? ((SubTitleDetails.UpiId) subTitleDetails).getId() : null;
        if (sVizei(id2)) {
            return id2;
        }
        return null;
    }

    public static /* synthetic */ AfGFIA gOqrBax(boolean z10, boolean z11, Long l10, int i10, long j10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            j10 = SFMiYa.eszJ2B0a();
        }
        return yiLiUsMh(z10, z11, l10, i10, j10);
    }

    public static final String gbFHS2(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList<String> arrayList = new ArrayList();
        Iterator<T> it2 = listSplit.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (!(((String) next).length() == 0)) {
                arrayList.add(next);
            }
        }
        for (String str2 : arrayList) {
            sb2.append(Character.toUpperCase(str2.charAt(0)));
            String strSubstring = str2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = strSubstring.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public static final void hOK23P5(Context context) {
        Context applicationContext;
        if (context != null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (Exception unused) {
                return;
            }
        } else {
            applicationContext = null;
        }
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            ChatCommunicatorImpl.Companion mY3jR = ChatCommunicatorImpl.INSTANCE;
            ChatCommunicatorImpl.class.getDeclaredMethod("init", Application.class).invoke(null, application);
        }
    }

    public static /* synthetic */ void htsFy(Activity activity, q7.Lx1jI.AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aAnYcst = q7.Lx1jI.AAnYcst.Allowed;
        }
        oqgjooY(activity, aAnYcst);
    }

    public static final String ivfTYNl(long j10) {
        String str = new SimpleDateFormat(sgXstV(j10) ? "dd MMM" : "dd MMM yyyy", Locale.ENGLISH).format(Long.valueOf(j10));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final int jAM6dcNA(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-2122759364);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2122759364, i11, -1, "com.paytm.android.chat.utils.getColorIdFromAttr (AppUtil.kt:665)");
        }
        int iEgsKh = com.paytm.android.chat.Bv3FS.egsKh((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), i10);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return iEgsKh;
    }

    public static final SpannableString jdF33N(String input, Function2 transForm, Function2 usernameSpan) {
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(transForm, "transForm");
        Intrinsics.checkNotNullParameter(usernameSpan, "usernameSpan");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(input);
        Regex regex = new Regex("@\\{(\\d+)\\}");
        while (true) {
            String string = spannableStringBuilder.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!regex.containsMatchIn(string)) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(spannableStringBuilder);
                Intrinsics.checkNotNullExpressionValue(spannableStringValueOf, "valueOf(...)");
                return spannableStringValueOf;
            }
            String str = null;
            MatchResult matchResultFind$default = Regex.find$default(regex, spannableStringBuilder, 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                str = (String) CollectionsKt.lastOrNull((List) groupValues);
            }
            if (matchResultFind$default != null && str != null) {
                int first = matchResultFind$default.getRange().getFirst();
                Pair pair = (Pair) transForm.invoke(str, Integer.valueOf(first));
                String str2 = (String) pair.component1();
                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                spannableStringBuilder = spannableStringBuilder.replace(matchResultFind$default.getRange().getFirst(), matchResultFind$default.getRange().getLast() + 1, (CharSequence) str2);
                Intrinsics.checkNotNullExpressionValue(spannableStringBuilder, "replace(...)");
                if (zBooleanValue) {
                    spannableStringBuilder.setSpan(usernameSpan.invoke(str, Boolean.valueOf(Intrinsics.areEqual(str2, "@You"))), first, str2.length() + first, 33);
                }
            }
        }
    }

    public static final Object kOOHmYh(String str, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke();
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Regex m7KrVcu() {
        return new Regex("[0-9]{3}XXXX[0-9]{3}", (Set<? extends RegexOption>) SetsKt.setOf(RegexOption.IGNORE_CASE));
    }

    public static final Regex mK94T() {
        return (Regex) aXYSYCVY.getValue();
    }

    public static final String mTWLV(long j10) {
        long days = TimeUnit.MILLISECONDS.toDays(SFMiYa.eszJ2B0a() - j10);
        if (0 <= days && days < 2) {
            return "1";
        }
        if (2 <= days && days < 8) {
            return "1 week";
        }
        if (8 <= days && days < 31) {
            return "1 month";
        }
        if (31 <= days && days < 91) {
            return "3 months";
        }
        if (91 <= days && days < 181) {
            return "6 months";
        }
        if (181 <= days && days < 366) {
            return "1 year";
        }
        if (366 > days || days >= 545) {
            return (545 > days || days >= 721) ? "2+ years" : "2 years";
        }
        return "1.5 year";
    }

    public static final boolean myMyVU() {
        return N2.MY3jR.eszJ2B0a().uYRSwDm().eszJ2B0a();
    }

    public static final String n84TFkA9(String str, Boolean bool, ChatUserType chatUserType) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return null;
        }
        if (chatUserType == ChatUserType.CUSTOMER || chatUserType == ChatUserType.MERCHANT) {
            return str;
        }
        return null;
    }

    public static final String nyeBEo(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        String str = "";
        for (byte b10 : bArrDigest) {
            String str2 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            str = str + str2;
        }
        return str;
    }

    public static final boolean oFBLnx7(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return Character.isLetter(str.charAt(0));
    }

    public static final String oZ7qYn(String str) {
        String str2;
        if (str == null) {
            return str;
        }
        try {
            str2 = str;
            try {
                List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
                String str3 = (String) CollectionsKt.first(listSplit$default);
                String str4 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
                if (str4 != null) {
                    str3 = str3 + "." + StringsKt.take(str4, 2);
                }
                String plainString = com.google.android.gms.internal.measurement.JQAVH.eszJ2B0a(new BigDecimal(str3)).toPlainString();
                Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
                String string = StringsKt.reversed((CharSequence) plainString).toString();
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, ".", 0, false, 6, (Object) null) + 1;
                StringBuffer stringBuffer = new StringBuffer("");
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i10 < string.length()) {
                    char cCharAt = string.charAt(i10);
                    int i13 = i11 + 1;
                    if (i11 > iIndexOf$default) {
                        i12++;
                    }
                    if (i12 > 2 && i12 % 2 == 1) {
                        stringBuffer.append(",");
                    }
                    stringBuffer.append(cCharAt);
                    i10++;
                    i11 = i13;
                }
                return stringBuffer.reverse().toString();
            } catch (Exception unused) {
                try {
                    return rjljd6i(str2);
                } catch (Exception unused2) {
                    return str2;
                }
            }
        } catch (Exception unused3) {
            str2 = str;
        }
    }

    public static final void oqgjooY(Activity context, q7.Lx1jI.AAnYcst flag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flag, "flag");
        p497q7.Lx1jI.pYrsb(context, flag);
    }

    public static final String osx7Pl0E(String str) {
        if (str == null) {
            return "";
        }
        String strJNLC3lHE = jNLC3lHE(str);
        if (strJNLC3lHE == null || strJNLC3lHE.length() <= 10) {
            return strJNLC3lHE;
        }
        int i10 = 0;
        if (StringsKt.startsWith$default(strJNLC3lHE, "+91", false, 2, (Object) null)) {
            i10 = 3;
        } else if (StringsKt.startsWith$default(strJNLC3lHE, "91", false, 2, (Object) null)) {
            i10 = 2;
        } else if (StringsKt.startsWith$default(strJNLC3lHE, "0", false, 2, (Object) null)) {
            i10 = 1;
        }
        String strSubstring = strJNLC3lHE.substring(i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.replace$default(StringsKt.trim((CharSequence) strSubstring).toString(), " ", "", false, 4, (Object) null);
    }

    public static final UserMetaData oyaOvpOs() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object pXVfQS(Context context, Bitmap bitmap, String str, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objDUI84 = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = p310k3.MY3jR.aXYSYCVY();
            AAnYcst aAnYcst = new AAnYcst(context, bitmap, null);
            mY3jR.L$0 = context;
            mY3jR.L$1 = str;
            mY3jR.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, aAnYcst, mY3jR);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) mY3jR.L$1;
            context = (Context) mY3jR.L$0;
            ResultKt.throwOnFailure(objDUI84);
        }
        Uri uri = (Uri) objDUI84;
        if (uri != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.addFlags(1);
            intent.setType("image/jpeg");
            intent.putExtra("android.intent.extra.STREAM", uri);
            if (str != null && !StringsKt.isBlank(str)) {
                intent.putExtra("android.intent.extra.TEXT", str);
            }
            context.startActivity(Intent.createChooser(intent, "Choose app"));
        }
        return Unit.INSTANCE;
    }

    public static final String q1ORKN(String str, boolean z10, String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        boolean zAreEqual = Intrinsics.areEqual(str, "91");
        if ((str == null || zAreEqual) && z10) {
            return "+91 " + phoneNumber;
        }
        if (str == null || zAreEqual) {
            return phoneNumber;
        }
        return ku.XbU7b.ANY_NON_NULL_MARKER + str + " " + phoneNumber;
    }

    public static final String qLLw0g(String mobileNumber) {
        Intrinsics.checkNotNullParameter(mobileNumber, "mobileNumber");
        boolean zOFBLnx7 = N2.MY3jR.eszJ2B0a().eImdmIyv().oFBLnx7();
        boolean zStartsWith$default = StringsKt.startsWith$default(mobileNumber, "+91", false, 2, (Object) null);
        if (mobileNumber.length() == 10 && zOFBLnx7) {
            return "+91 " + mobileNumber;
        }
        if (!zStartsWith$default || zOFBLnx7) {
            return mobileNumber;
        }
        String strSubstring = mobileNumber.substring(3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.trim((CharSequence) strSubstring).toString();
    }

    public static final double rJCQt16(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return -1.0d;
            }
            Intrinsics.checkNotNull(str);
            return new BigDecimal(new Regex("\\.0*$").replace(new Regex("^\\s+").replace(StringsKt.trim((CharSequence) new Regex("[₹, ]").replace(str, "")).toString(), ""), "")).doubleValue();
        } catch (Exception unused) {
            return -1.0d;
        }
    }

    public static final String rjljd6i(String str) {
        return NumberFormat.getNumberInstance(new Locale("en", "IN")).format(Double.parseDouble(str));
    }

    public static final Regex rrOpSI() {
        return new Regex("[+].*[0-9].* [0-9]{3}.*[X].*[0-9]{3}", (Set<? extends RegexOption>) SetsKt.setOf(RegexOption.IGNORE_CASE));
    }

    public static final long rtsRj(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(2058439755);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(2058439755, i11, -1, "com.paytm.android.chat.utils.getColorResourceFromId (AppUtil.kt:670)");
        }
        long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(jAM6dcNA(i10, sFMiYa, i11 & 14), sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jEszJ2B0a;
    }

    public static final Gson sMxPLer() {
        return eszJ2B0a;
    }

    public static final boolean sVizei(String str) {
        Pattern patternCompile = Pattern.compile("^([6,7,8,9]{1}+[0-9]{9})$");
        if (str == null) {
            str = "";
        }
        Matcher matcher = patternCompile.matcher(str);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        return matcher.find();
    }

    public static final boolean sgXstV(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy", Locale.ENGLISH);
        return Intrinsics.areEqual(simpleDateFormat.format(Long.valueOf(j10)), simpleDateFormat.format(Long.valueOf(SFMiYa.eszJ2B0a())));
    }

    public static final String supclA(String str, Long l10) {
        String queryParameter;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        if (!StringsKt.isBlank(str) && l10 == null) {
            return str;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Uri uri = Uri.parse(str);
            if (uri == null || (queryParameter = uri.getQueryParameter("id")) == null || StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "tDate", false, 2, (Object) null)) {
                return str;
            }
            String str2 = queryParameter + ":tDate:" + l10;
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str3 : uri.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str3, "id")) {
                    builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                }
            }
            builderClearQuery.appendQueryParameter("id", str2);
            return URLDecoder.decode(builderClearQuery.build().toString());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            return (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }
    }

    public static final AdminMessageBean uTIfLNK0(p552s2.MY3jR chatMessageEntity) {
        Object next;
        Intrinsics.checkNotNullParameter(chatMessageEntity, "chatMessageEntity");
        AdminMessageBean adminMessageBean = new AdminMessageBean();
        adminMessageBean.rjljd6i(chatMessageEntity.getData());
        ArrayList arrayListOZ7qYn = adminMessageBean.oZ7qYn();
        if (arrayListOZ7qYn != null) {
            Iterator it2 = arrayListOZ7qYn.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((AdminMessageBean.MY3jR) next).getUserId(), N2.MY3jR.eszJ2B0a().mK94T().getUserId()));
            AdminMessageBean.MY3jR mY3jR = (AdminMessageBean.MY3jR) next;
            if (mY3jR != null) {
                String title = mY3jR.getData().getTitle();
                if (title == null) {
                    title = "";
                }
                adminMessageBean.title = SpannableString.valueOf(title);
                adminMessageBean.message = SpannableString.valueOf(mY3jR.getData().getMessage());
                adminMessageBean.previewText = mY3jR.getPreviewText();
                adminMessageBean.messageId = String.valueOf(chatMessageEntity.getMessageId());
                Long createdAt = chatMessageEntity.getCreatedAt();
                adminMessageBean.time = createdAt != null ? createdAt.longValue() : 0L;
            }
        }
        return adminMessageBean;
    }

    public static final p402n2.MY3jR uYRSwDm(String str) {
        p402n2.AAnYcst aAnYcst;
        Object next;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        List list = (List) eszJ2B0a.fromJson(str, new TypeToken<List<? extends p402n2.AAnYcst>>() { // from class: com.paytm.android.chat.utils.AppUtilKt$getAdminMessageData$listType$1
        }.getType());
        if (list != null) {
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((p402n2.AAnYcst) next).getUserId(), N2.MY3jR.eszJ2B0a().mK94T().getUserId()));
            aAnYcst = (p402n2.AAnYcst) next;
        } else {
            aAnYcst = null;
        }
        if (aAnYcst == null) {
            return null;
        }
        return new p402n2.MY3jR(list);
    }

    public static /* synthetic */ Object wZvYQ(String str, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return kOOHmYh(str, function0);
    }

    public static final String wtGiK9b(String cmId, String channelTitle) {
        Intrinsics.checkNotNullParameter(cmId, "cmId");
        Intrinsics.checkNotNullParameter(channelTitle, "channelTitle");
        return Intrinsics.areEqual(cmId, channelTitle) ? "" : qLLw0g(cmId);
    }

    public static final boolean ydGaB1bU(boolean z10, String str, String str2) {
        if (Intrinsics.areEqual(str2, "UPI_REQUEST")) {
            return true;
        }
        Integer intOrNull = str != null ? StringsKt.toIntOrNull(str) : null;
        if (z10) {
            return intOrNull == null || intOrNull.intValue() == 3 || intOrNull.intValue() == 1;
        }
        return intOrNull == null || intOrNull.intValue() == 3 || intOrNull.intValue() == 2;
    }

    public static final AfGFIA yiLiUsMh(boolean z10, boolean z11, Long l10, int i10, long j10) {
        if (z11) {
            return (l10 == null || l10.longValue() <= 0 || !egsKh(l10.longValue(), i10, j10)) ? AfGFIA.PREVIEW : AfGFIA.IDENTIFIER;
        }
        return z10 ? AfGFIA.PIN_SUBTITLE : AfGFIA.IDENTIFIER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static final C2.RFQ3AA8 yxejkub(String input, Function2 transForm) {
        int i10;
        String str;
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(transForm, "transForm");
        StringBuilder sb2 = new StringBuilder(input);
        Regex regex = new Regex("@\\{(\\d+)\\}");
        ArrayList<androidx.compose.ui.text.LNd998w.RFQ3AA8> arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            i10 = 1;
            str = 0;
            str = 0;
            if (!regex.containsMatchIn(string)) {
                break;
            }
            MatchResult matchResultFind$default = Regex.find$default(regex, sb2, 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
                str = (String) CollectionsKt.lastOrNull((List) groupValues);
            }
            if (matchResultFind$default != null && str != 0) {
                int first = matchResultFind$default.getRange().getFirst();
                if (first > i12) {
                    arrayList.add(new androidx.compose.ui.text.LNd998w.RFQ3AA8(sb2.substring(i12, first), i12, first, "text"));
                    i12 = first;
                }
                Pair pair = (Pair) transForm.invoke(str, Integer.valueOf(first));
                String str2 = (String) pair.component1();
                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                int length = str2.length() + first;
                sb2 = sb2.replace(matchResultFind$default.getRange().getFirst(), matchResultFind$default.getRange().getLast() + 1, str2);
                Intrinsics.checkNotNullExpressionValue(sb2, "replace(...)");
                if (zBooleanValue) {
                    arrayList.add(new androidx.compose.ui.text.LNd998w.RFQ3AA8(str2, first, length, str));
                    i12 = length;
                }
            }
        }
        if (i12 < sb2.length()) {
            arrayList.add(new androidx.compose.ui.text.LNd998w.RFQ3AA8(sb2.substring(i12, sb2.length()), i12, sb2.length(), "text"));
        }
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(i11, i10, str);
        for (androidx.compose.ui.text.LNd998w.RFQ3AA8 rfq3aa8 : arrayList) {
            if (Intrinsics.areEqual(rfq3aa8.dUI84(), "text")) {
                mY3jR.zPJpxWz((String) rfq3aa8.ivfTYNl());
            } else {
                mY3jR.yxejkub(rfq3aa8.dUI84(), (String) rfq3aa8.ivfTYNl());
                mY3jR.zPJpxWz((String) rfq3aa8.ivfTYNl());
                mY3jR.q1ORKN();
            }
        }
        return new C2.RFQ3AA8(mY3jR.rJCQt16(), ComposeList.INSTANCE.eszJ2B0a(arrayList));
    }

    public static final String z3luKc(Function0... inputs) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        String str = null;
        for (Function0 function0 : inputs) {
            str = (String) function0.invoke();
            if (str != null && !StringsKt.isBlank(str)) {
                return str;
            }
        }
        return str;
    }

    public static final String zDWsfFRp(String... item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return ArraysKt.joinToString$default(item, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static final String zPJpxWz(long j10) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        String str = new SimpleDateFormat("dd/MM/yyyy hh:mm aa", Locale.ENGLISH).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void zlPyDfl(Activity activity, String toastMessage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
        if (com.paytm.android.chat.Bv3FS.eszJ2B0a(activity)) {
            Toast.makeText(activity, toastMessage, 1).show();
        }
    }

    public static final String jNLC3lHE(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        return !TextUtils.isEmpty(number) ? StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim((CharSequence) number).toString(), "[^\\d+]", HKdYpEQOaC.TvBGltJYnU, false, 4, (Object) null), " ", HKdYpEQOaC.TvBGltJYnU, false, 4, (Object) null) : number;
    }
}
