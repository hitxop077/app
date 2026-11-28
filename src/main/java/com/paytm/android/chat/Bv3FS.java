package com.paytm.android.chat;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import com.paytm.android.chat.data.db.room.entry.DBUserEntry;
import com.paytm.android.chat.utils.AppUtilKt;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.BankingInfo;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ EditText $this_getOnTextChangedListener;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(EditText editText, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$this_getOnTextChangedListener = editText;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(EditText editText, TextWatcher textWatcher) {
            editText.removeTextChangedListener(textWatcher);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$this_getOnTextChangedListener, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                EditText editText = this.$this_getOnTextChangedListener;
                final MY3jR mY3jR = new MY3jR(jmXmcSi);
                editText.addTextChangedListener(mY3jR);
                final EditText editText2 = this.$this_getOnTextChangedListener;
                Function0 function0 = new Function0() { // from class: com.paytm.android.chat.VVpVRy
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Bv3FS.AAnYcst.invokeSuspend$lambda$1(editText2, mY3jR);
                    }
                };
                this.label = 1;
                if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements TextWatcher {
            public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi njNibPNp;

            public MY3jR(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
                this.njNibPNp = jmXmcSi;
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                if (charSequence != null) {
                    this.njNibPNp.eLbhX59K(charSequence.toString());
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR implements View.OnClickListener {
        public final /* synthetic */ Function0 gmzPK;
        public long njNibPNp;
        public final /* synthetic */ long vo5p9AUA;

        public MY3jR(long j10, Function0 function0) {
            this.vo5p9AUA = j10;
            this.gmzPK = function0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            Intrinsics.checkNotNullParameter(v10, "v");
            if (SystemClock.elapsedRealtime() - this.njNibPNp < this.vo5p9AUA) {
                return;
            }
            this.gmzPK.invoke();
            this.njNibPNp = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ EditText $this_getOnTextChangedListener;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(EditText editText, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$this_getOnTextChangedListener = editText;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$this_getOnTextChangedListener, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                String string = this.$this_getOnTextChangedListener.getText().toString();
                this.label = 1;
                if (jqavh.emit(string, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final String aXYSYCVY(ChatPayeeUser chatPayeeUser) {
        Intrinsics.checkNotNullParameter(chatPayeeUser, "<this>");
        boolean z10 = chatPayeeUser instanceof CustomerChatPayeeUser;
        String str = ChannelCustomType.Types.P2P.USER;
        if (z10) {
            return ChannelCustomType.Types.P2P.USER;
        }
        if (chatPayeeUser instanceof MerchantChatPayeeUser) {
            return ChannelCustomType.Types.P2C.STORE;
        }
        if (chatPayeeUser instanceof BankChatPayeeUser) {
            return ChannelCustomType.Types.P2BK.BANK;
        }
        if (chatPayeeUser instanceof VpaChatPayeeUser) {
            VpaChatPayeeUser vpaChatPayeeUser = (VpaChatPayeeUser) chatPayeeUser;
            boolean zEquals = StringsKt.equals(vpaChatPayeeUser.getTxnCategory(), "VPA2VPA", true);
            str = ChannelCustomType.Types.P2C.VPA;
            if (zEquals) {
                return ChannelCustomType.Types.P2C.VPA;
            }
            if (StringsKt.equals(vpaChatPayeeUser.getTxnCategory(), "VPA2MERCHANT", true)) {
                return ChannelCustomType.Types.P2C.VPAM;
            }
        }
        return str;
    }

    public static final void bsO5Vo(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str == null || StringsKt.isBlank(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str);
        }
    }

    public static final void c1pvtY(EditText editText, int i10, int i11) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        editText.setHintTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(editText.getContext(), i10));
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(editText.getContext(), i11);
        Drawable[] compoundDrawables = editText.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        Drawable drawable = (Drawable) ArraysKt.getOrNull(compoundDrawables, 0);
        Drawable drawable2 = null;
        if (drawable != null) {
            drawable.setTint(iELbhX59K);
        } else {
            drawable = null;
        }
        Drawable[] compoundDrawables2 = editText.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables2, "getCompoundDrawables(...)");
        Drawable drawable3 = (Drawable) ArraysKt.getOrNull(compoundDrawables2, 1);
        if (drawable3 != null) {
            drawable3.setTint(iELbhX59K);
            Unit unit = Unit.INSTANCE;
        } else {
            drawable3 = null;
        }
        Drawable[] compoundDrawables3 = editText.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables3, "getCompoundDrawables(...)");
        Drawable drawable4 = (Drawable) ArraysKt.getOrNull(compoundDrawables3, 2);
        if (drawable4 != null) {
            drawable4.setTint(iELbhX59K);
            Unit unit2 = Unit.INSTANCE;
        } else {
            drawable4 = null;
        }
        Drawable[] compoundDrawables4 = editText.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables4, "getCompoundDrawables(...)");
        Drawable drawable5 = (Drawable) ArraysKt.getOrNull(compoundDrawables4, 3);
        if (drawable5 != null) {
            drawable5.setTint(iELbhX59K);
            Unit unit3 = Unit.INSTANCE;
            drawable2 = drawable5;
        }
        editText.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable3, drawable4, drawable2);
    }

    public static final String dUI84(p217h2.MY3jR mY3jR, String defaultSource) {
        String strOZ7qYn;
        Intrinsics.checkNotNullParameter(defaultSource, "defaultSource");
        if (mY3jR != null) {
            if (mY3jR.isFromDeeplink()) {
                strOZ7qYn = mY3jR.getDlSource();
            } else {
                MPCChatSourceTracker source = mY3jR.getSource();
                strOZ7qYn = source != null ? oZ7qYn(source) : null;
            }
            if (strOZ7qYn != null) {
                return strOZ7qYn;
            }
        }
        return defaultSource;
    }

    public static final void eImdmIyv(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 4 : 0);
    }

    public static final void eLbhX59K(View view, long j10, Function0 action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        view.setOnClickListener(new MY3jR(j10, action));
    }

    public static final void eTQUrp(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 8);
    }

    public static final int egsKh(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public static final boolean eszJ2B0a(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static final String fk0tr(Map map, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map != null ? map.get(key) : null;
        return gA0EO(obj instanceof String ? (String) obj : null);
    }

    public static final String gA0EO(String str) {
        if (str == null || StringsKt.trim((CharSequence) str).toString().length() == 0) {
            return null;
        }
        return str;
    }

    public static final kotlinx.coroutines.flow.HicDZW ivfTYNl(EditText editText, long j10) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        return kotlinx.coroutines.flow.Lx1jI.yxejkub(kotlinx.coroutines.flow.Lx1jI.hOK23P5(kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new AAnYcst(editText, null)), new RFQ3AA8(editText, null)), j10);
    }

    public static final Long jAM6dcNA(Map map, String key) {
        String strGA0EO;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map != null ? map.get(key) : null;
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Double) {
            return Long.valueOf((long) ((Number) obj).doubleValue());
        }
        if (obj instanceof Float) {
            return Long.valueOf((long) ((Number) obj).floatValue());
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String) || (strGA0EO = gA0EO((String) obj)) == null) {
            return null;
        }
        return StringsKt.toLongOrNull(strGA0EO);
    }

    public static final void jdF33N(Context context, String msg) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Toast.makeText(context, msg, 0).show();
    }

    public static final void mK94T(View view, int i10, int i11) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i11;
        view.setLayoutParams(layoutParams);
    }

    public static final boolean mTWLV(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return (StringsKt.startsWith$default(str, ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null) ? AppUtilKt.mK94T() : AppUtilKt.eImdmIyv()).matches(str);
    }

    public static /* synthetic */ void n84TFkA9(EditText editText, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = NUIvmoc.chat_color_8A101010;
        }
        oyaOvpOs(editText, i10);
    }

    public static final void nyeBEo(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final String oZ7qYn(MPCChatSourceTracker mPCChatSourceTracker) {
        Intrinsics.checkNotNullParameter(mPCChatSourceTracker, "<this>");
        String name = mPCChatSourceTracker.getName();
        if (name == null || StringsKt.isBlank(name)) {
            return mPCChatSourceTracker.getVerticalID().name();
        }
        return mPCChatSourceTracker.getVerticalID() + "_" + mPCChatSourceTracker.getName();
    }

    public static /* synthetic */ kotlinx.coroutines.flow.HicDZW osx7Pl0E(EditText editText, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 300;
        }
        return ivfTYNl(editText, j10);
    }

    public static final void oyaOvpOs(EditText editText, int i10) {
        Intrinsics.checkNotNullParameter(editText, "<this>");
        editText.setHintTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(editText.getContext(), i10));
        Drawable[] compoundDrawables = editText.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        Drawable drawable = (Drawable) ArraysKt.getOrNull(compoundDrawables, 0);
        Drawable drawable2 = null;
        if (drawable != null) {
            drawable.setTintList(null);
        } else {
            drawable = null;
        }
        Drawable[] compoundDrawables2 = editText.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables2, "getCompoundDrawables(...)");
        Drawable drawable3 = (Drawable) ArraysKt.getOrNull(compoundDrawables2, 1);
        if (drawable3 != null) {
            drawable3.setTintList(null);
            Unit unit = Unit.INSTANCE;
        } else {
            drawable3 = null;
        }
        Drawable[] compoundDrawables3 = editText.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables3, "getCompoundDrawables(...)");
        Drawable drawable4 = (Drawable) ArraysKt.getOrNull(compoundDrawables3, 2);
        if (drawable4 != null) {
            drawable4.setTintList(null);
            Unit unit2 = Unit.INSTANCE;
        } else {
            drawable4 = null;
        }
        Drawable[] compoundDrawables4 = editText.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables4, "getCompoundDrawables(...)");
        Drawable drawable5 = (Drawable) ArraysKt.getOrNull(compoundDrawables4, 3);
        if (drawable5 != null) {
            drawable5.setTintList(null);
            Unit unit3 = Unit.INSTANCE;
            drawable2 = drawable5;
        }
        editText.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable3, drawable4, drawable2);
    }

    public static final String q1ORKN(String str, Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return (String) block.invoke(str);
    }

    public static final void qLLw0g(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final boolean rJCQt16(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getVisibility() == 0;
    }

    public static final String rjljd6i(MTSDKPostPaymentResponse mTSDKPostPaymentResponse) {
        Intrinsics.checkNotNullParameter(mTSDKPostPaymentResponse, "<this>");
        String upperCase = mTSDKPostPaymentResponse.getTransactionStatus().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public static final long rtsRj(ANa7XE.MY3jR mY3jR, String colorString) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        return IvVqPzQ.aXYSYCVY(Color.parseColor(colorString));
    }

    public static final String sMxPLer(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (StringsKt.indexOf$default((CharSequence) str, '\'', 0, false, 6, (Object) null) != -1) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '\'') {
                    sb2.append('\'');
                }
                sb2.append(cCharAt);
            }
        } else {
            sb2.append(str);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void uTIfLNK0(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final boolean uYRSwDm(List list, List other) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return list.size() == other.size() && Intrinsics.areEqual(CollectionsKt.toSet(list), CollectionsKt.toSet(other));
    }

    public static final void wtGiK9b(Context context, String msg) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Toast.makeText(context, msg, 1).show();
    }

    public static final boolean yxejkub(DBUserEntry.VerifiedNameModel verifiedNameModel) {
        String verifiedName;
        if (verifiedNameModel == null || verifiedNameModel.getVerifiedNameTimeStamp() == null || (verifiedName = verifiedNameModel.getVerifiedName()) == null || StringsKt.isBlank(verifiedName)) {
            return true;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(verifiedNameModel.getVerifiedNameTimeStamp().longValue());
        calendar.add(6, 30);
        return calendar.getTimeInMillis() < com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
    }

    public static final int z3luKc(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.data;
    }

    public static final void zDWsfFRp(Ra.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null || rfq3aa8.isDisposed()) {
            return;
        }
        rfq3aa8.dispose();
    }

    public static final String zPJpxWz(BankingInfo bankingInfo) {
        Intrinsics.checkNotNullParameter(bankingInfo, "<this>");
        if (AppUtilKt.sVizei(bankingInfo.getBankVerifiedName())) {
            return null;
        }
        return bankingInfo.getBankVerifiedName();
    }
}
