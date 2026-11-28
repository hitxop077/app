package net.one97.paytm.passbook.utility;

import Hg.LogoOrder;
import Hg.NameOrder;
import Hg.SecondPartyInfo;
import Lg.UpiBannerItem;
import Mg.PaymentHistoryTransactionItems;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Patterns;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.callback.ContactsQueryCallback;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import easypay.manager.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.beans.searchFilterV2.DateRange;
import net.one97.paytm.passbook.beans.searchFilterV2.UthFilter;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RNKsLmd {
    public static boolean aXYSYCVY;
    public static final RNKsLmd eszJ2B0a = new RNKsLmd();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.utility.EY5bX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RNKsLmd.k85yoboL();
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.utility.Qq2TyU2J
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RNKsLmd.aB0u11();
        }
    });
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: net.one97.paytm.passbook.utility.RNKsLmd$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1794AAnYcst extends AAnYcst {
            public static final C1794AAnYcst eszJ2B0a = new C1794AAnYcst();

            public C1794AAnYcst() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public static final MY3jR eszJ2B0a = new MY3jR();

            public MY3jR() {
                super(null);
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r implements Function1 {
        public final /* synthetic */ RFQ3AA8 njNibPNp;

        public AXWzg4r(RFQ3AA8 rfq3aa8) {
            this.njNibPNp = rfq3aa8;
        }

        public final void eszJ2B0a(Throwable th2) {
            this.njNibPNp.aXYSYCVY(null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return RNKsLmd.eszJ2B0a.akPTh9t();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $callback;
        final /* synthetic */ PaymentHistoryTransactionItems $item;
        final /* synthetic */ PaymentHistoryTransactionItems $txn;
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $it;
            final /* synthetic */ String $name;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String str, String str2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$it = str;
                this.$name = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$it, this.$name, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                String str = this.$it;
                String str2 = this.$name;
                this.label = 1;
                Object objKOOHmYh = rNKsLmd.kOOHmYh(str, str2, this);
                return objKOOHmYh == coroutine_suspended ? coroutine_suspended : objKOOHmYh;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(PaymentHistoryTransactionItems paymentHistoryTransactionItems, PaymentHistoryTransactionItems paymentHistoryTransactionItems2, Function0<Unit> function0, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$txn = paymentHistoryTransactionItems;
            this.$item = paymentHistoryTransactionItems2;
            this.$callback = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$txn, this.$item, this.$callback, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x007e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String name;
            SecondPartyInfo secondPartyInfo;
            String mobileNumber;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            String str2 = "";
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SecondPartyInfo secondPartyInfo2 = this.$txn.getSecondPartyInfo();
                name = secondPartyInfo2 != null ? secondPartyInfo2.getName() : null;
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                SecondPartyInfo secondPartyInfo3 = this.$txn.getSecondPartyInfo();
                if (rNKsLmd.elpzZmY(secondPartyInfo3 != null ? secondPartyInfo3.getCountryCode() : null) && (secondPartyInfo = this.$txn.getSecondPartyInfo()) != null && (mobileNumber = secondPartyInfo.getMobileNumber()) != null) {
                    kotlinx.coroutines.UjGBKKw ujGBKKwEszJ2B0a = p467p7.AAnYcst.eszJ2B0a.eszJ2B0a();
                    MY3jR mY3jR = new MY3jR(mobileNumber, name, null);
                    this.L$0 = name;
                    this.label = 1;
                    Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwEszJ2B0a, mY3jR, this);
                    if (objDUI84 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = name;
                    obj = objDUI84;
                }
                RNKsLmd rNKsLmd2 = RNKsLmd.eszJ2B0a;
                PaymentHistoryTransactionItems paymentHistoryTransactionItems = this.$item;
                if (str2.length() != 0) {
                    name = str2;
                }
                rNKsLmd2.h50zL1N(paymentHistoryTransactionItems, name);
                this.$callback.invoke();
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            String str3 = (String) obj;
            str2 = str3 != null ? str3 : "";
            name = str;
            RNKsLmd rNKsLmd3 = RNKsLmd.eszJ2B0a;
            PaymentHistoryTransactionItems paymentHistoryTransactionItems2 = this.$item;
            if (str2.length() != 0) {
                name = str2;
            }
            rNKsLmd3.h50zL1N(paymentHistoryTransactionItems2, name);
            this.$callback.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ Continuation<String> $cont;
        final /* synthetic */ String $defaultValue;
        final /* synthetic */ String $mobileNumber;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements ContactsQueryCallback {
            public final /* synthetic */ String aXYSYCVY;
            public final /* synthetic */ Continuation eszJ2B0a;

            public MY3jR(Continuation continuation, String str) {
                this.eszJ2B0a = continuation;
                this.aXYSYCVY = str;
            }

            @Override // com.paytm.contactsSdk.api.callback.ContactsQueryCallback
            public void onContactsAvailable(List list, ContactsErrorType contactsErrorType) {
                Intrinsics.checkNotNullParameter(contactsErrorType, "contactsErrorType");
                if (list == null || list.isEmpty()) {
                    Continuation continuation = this.eszJ2B0a;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(this.aXYSYCVY));
                } else {
                    Continuation continuation2 = this.eszJ2B0a;
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m429constructorimpl(((ContactModel) list.get(0)).getName()));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Gyx10a(String str, Continuation<? super String> continuation, String str2, Continuation<? super Gyx10a> continuation2) {
            super(2, continuation2);
            this.$mobileNumber = str;
            this.$cont = continuation;
            this.$defaultValue = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Gyx10a(this.$mobileNumber, this.$cont, this.$defaultValue, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ContactsProvider.INSTANCE.fetchContacts(new MY3jR(this.$cont, this.$defaultValue), new ContactsQuery.Builder().searchKey(this.$mobileNumber).offset(0).build(), BgOcqi.eszJ2B0a.ivfTYNl());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi implements B7.RFQ3AA8 {
        public final /* synthetic */ AppCompatImageView aXYSYCVY;
        public final /* synthetic */ LinearLayoutCompat eszJ2B0a;

        public H8UuVVi(LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView) {
            this.eszJ2B0a = linearLayoutCompat;
            this.aXYSYCVY = appCompatImageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (bitmap != null) {
                LinearLayoutCompat linearLayoutCompat = this.eszJ2B0a;
                AppCompatImageView appCompatImageView = this.aXYSYCVY;
                if (linearLayoutCompat != null) {
                    net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(linearLayoutCompat, false, 1, null);
                }
                if (appCompatImageView != null) {
                    appCompatImageView.setImageBitmap(bitmap);
                }
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            LinearLayoutCompat linearLayoutCompat = this.eszJ2B0a;
            if (linearLayoutCompat != null) {
                net.one97.paytm.passbook.utility.NUIvmoc.jAM6dcNA(linearLayoutCompat);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RNKsLmd.this.yiLiUsMh(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ int $j;
        final /* synthetic */ ArrayList<LogoOrder> $logoOrder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(ArrayList<LogoOrder> arrayList, int i10, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$logoOrder = arrayList;
            this.$j = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$logoOrder, this.$j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            String value = this.$logoOrder.get(this.$j).getValue();
            if (value == null) {
                value = "";
            }
            this.label = 1;
            Object objKOOHmYh = rNKsLmd.kOOHmYh(value, "", this);
            return objKOOHmYh == coroutine_suspended ? coroutine_suspended : objKOOHmYh;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 implements B7.RFQ3AA8 {
        public final /* synthetic */ LogoOrder aXYSYCVY;
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        public Jg4Z0Io9(kotlinx.coroutines.SFMiYa sFMiYa, LogoOrder logoOrder) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = logoOrder;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            try {
                if (this.eszJ2B0a.isActive()) {
                    LogoOrder logoOrder = this.aXYSYCVY;
                    boolean z10 = false;
                    if (bitmap != null && net.one97.paytm.passbook.utility.NUIvmoc.dUI84(bitmap)) {
                        z10 = true;
                    }
                    logoOrder.setAspectRatioMatched(z10);
                    this.aXYSYCVY.setLoadable(true);
                    kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(this.aXYSYCVY));
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            try {
                if (this.eszJ2B0a.isActive()) {
                    kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
                    Result.Companion companion = Result.INSTANCE;
                    sFMiYa.resumeWith(Result.m429constructorimpl(this.aXYSYCVY));
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $callback;
        final /* synthetic */ PaymentHistoryTransactionItems $item;
        final /* synthetic */ PaymentHistoryTransactionItems $txn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(PaymentHistoryTransactionItems paymentHistoryTransactionItems, PaymentHistoryTransactionItems paymentHistoryTransactionItems2, Function0<Unit> function0, Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
            this.$txn = paymentHistoryTransactionItems;
            this.$item = paymentHistoryTransactionItems2;
            this.$callback = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JmXmcSi(this.$txn, this.$item, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                SecondPartyInfo secondPartyInfo = this.$txn.getSecondPartyInfo();
                String mobileNumber = secondPartyInfo != null ? secondPartyInfo.getMobileNumber() : null;
                if (mobileNumber != null && mobileNumber.length() != 0) {
                    SecondPartyInfo secondPartyInfo2 = this.$txn.getSecondPartyInfo();
                    String countryCode = secondPartyInfo2 != null ? secondPartyInfo2.getCountryCode() : null;
                    if (countryCode != null && countryCode.length() != 0) {
                        RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                        SecondPartyInfo secondPartyInfo3 = this.$txn.getSecondPartyInfo();
                        if (rNKsLmd.elpzZmY(secondPartyInfo3 != null ? secondPartyInfo3.getCountryCode() : null)) {
                            SecondPartyInfo secondPartyInfo4 = this.$txn.getSecondPartyInfo();
                            arrayList.add(new LogoOrder(PassbookAppUtils.TYPE_PHONENUMBER, secondPartyInfo4 != null ? secondPartyInfo4.getMobileNumber() : null, false, false, null, 28, null));
                        }
                    }
                }
                SecondPartyInfo secondPartyInfo5 = this.$txn.getSecondPartyInfo();
                arrayList.add(new LogoOrder(PassbookAppUtils.TYPE_URL, secondPartyInfo5 != null ? secondPartyInfo5.getLogoUrl() : null, false, false, null, 28, null));
                SecondPartyInfo secondPartyInfo6 = this.$txn.getSecondPartyInfo();
                String mobileNumber2 = secondPartyInfo6 != null ? secondPartyInfo6.getMobileNumber() : null;
                if (mobileNumber2 != null && mobileNumber2.length() != 0) {
                    SecondPartyInfo secondPartyInfo7 = this.$txn.getSecondPartyInfo();
                    String countryCode2 = secondPartyInfo7 != null ? secondPartyInfo7.getCountryCode() : null;
                    if (countryCode2 != null && countryCode2.length() != 0) {
                        RNKsLmd rNKsLmd2 = RNKsLmd.eszJ2B0a;
                        SecondPartyInfo secondPartyInfo8 = this.$txn.getSecondPartyInfo();
                        if (rNKsLmd2.elpzZmY(secondPartyInfo8 != null ? secondPartyInfo8.getCountryCode() : null)) {
                            SecondPartyInfo secondPartyInfo9 = this.$txn.getSecondPartyInfo();
                            arrayList.add(new LogoOrder(PassbookAppUtils.TYPE_CONTACT_INITIALS, secondPartyInfo9 != null ? secondPartyInfo9.getMobileNumber() : null, false, false, null, 28, null));
                        }
                    }
                }
                SecondPartyInfo secondPartyInfo10 = this.$txn.getSecondPartyInfo();
                arrayList.add(new LogoOrder(PassbookAppUtils.TYPE_URL, secondPartyInfo10 != null ? secondPartyInfo10.getFallbackLogoUrl() : null, false, false, null, 28, null));
                SecondPartyInfo secondPartyInfo11 = this.$txn.getSecondPartyInfo();
                arrayList.add(new LogoOrder("STRING", p497q7.Lx1jI.yeAakhkZ(secondPartyInfo11 != null ? secondPartyInfo11.getName() : null), false, false, null, 28, null));
                net.one97.paytm.passbook.utility.JmXmcSi jmXmcSi = net.one97.paytm.passbook.utility.JmXmcSi.eszJ2B0a;
                SecondPartyInfo secondPartyInfo12 = this.$txn.getSecondPartyInfo();
                String logoUrl = secondPartyInfo12 != null ? secondPartyInfo12.getLogoUrl() : null;
                this.label = 1;
                obj = jmXmcSi.zDWsfFRp(arrayList, logoUrl, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            RNKsLmd.eszJ2B0a.pwNLHN6(this.$item, (LogoOrder) obj);
            this.$callback.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatUserType.values().length];
            try {
                iArr[ChatUserType.CUSTOMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatUserType.MERCHANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatUserType.VPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatUserType.BANK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends com.paytm.utility.permission.JQAVH {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ Function0 eszJ2B0a;

        public LksRT6(Function0 function0, Function0 function1) {
            this.eszJ2B0a = function0;
            this.aXYSYCVY = function1;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            this.aXYSYCVY.invoke();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            String str;
            boolean z10 = false;
            if ((arrayList != null ? arrayList.size() : 0) > 0) {
                if (arrayList != null && (str = (String) arrayList.get(0)) != null && str.equals("android.permission.POST_NOTIFICATIONS")) {
                    z10 = true;
                }
                if (z10) {
                    this.eszJ2B0a.invoke();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $mContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(Context context, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$mContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$mContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return p497q7.Lx1jI.k3b39g5(this.$mContext);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void onError(String str);

        void onSuccess(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY.eszJ2B0a(PassbookCacheDB.INSTANCE.eLbhX59K(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()));
                if (aAnYcstEszJ2B0a != null) {
                    this.label = 1;
                    if (aAnYcstEszJ2B0a.zDWsfFRp(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        final /* synthetic */ Continuation<String> $cont;
        final /* synthetic */ String $mobileNumber;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements ContactsQueryCallback {
            public final /* synthetic */ Continuation aXYSYCVY;
            public final /* synthetic */ String eszJ2B0a;

            public MY3jR(String str, Continuation continuation) {
                this.eszJ2B0a = str;
                this.aXYSYCVY = continuation;
            }

            @Override // com.paytm.contactsSdk.api.callback.ContactsQueryCallback
            public void onContactsAvailable(List list, ContactsErrorType contactsErrorType) {
                JSONObject jSONObjectOptJSONObject;
                Intrinsics.checkNotNullParameter(contactsErrorType, "contactsErrorType");
                Objects.toString(list);
                if (list == null) {
                    this.aXYSYCVY.resumeWith(Result.m429constructorimpl(""));
                    return;
                }
                Continuation continuation = this.aXYSYCVY;
                if (list.isEmpty()) {
                    continuation.resumeWith(Result.m429constructorimpl(""));
                    return;
                }
                String featureJson = ((ContactModel) list.get(0)).getFeatureJson();
                if (featureJson == null) {
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(((ContactModel) list.get(0)).getPhotoUri()));
                    return;
                }
                JSONObject jSONObject = new JSONObject(featureJson);
                if (jSONObject.has("image") && jSONObject.optJSONObject("image") != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("image")) != null && jSONObjectOptJSONObject.has("value")) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("image");
                    if (!TextUtils.isEmpty(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("value") : null)) {
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("image");
                        continuation.resumeWith(Result.m429constructorimpl(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("value") : null));
                        return;
                    }
                }
                Result.Companion companion2 = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(((ContactModel) list.get(0)).getPhotoUri()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public NUIvmoc(String str, Continuation<? super String> continuation, Continuation<? super NUIvmoc> continuation2) {
            super(2, continuation2);
            this.$mobileNumber = str;
            this.$cont = continuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new NUIvmoc(this.$mobileNumber, this.$cont, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ContactsProvider.INSTANCE.fetchContacts(new MY3jR(this.$mobileNumber, this.$cont), new ContactsQuery.Builder().searchKey(this.$mobileNumber).offset(0).build(), BgOcqi.eszJ2B0a.ivfTYNl());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 implements Function1 {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public O5Z56VT6(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(String str) {
            if (this.njNibPNp.isActive()) {
                this.njNibPNp.resumeWith(Result.m429constructorimpl(str));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public volatile Function1 eszJ2B0a;

        public final void aXYSYCVY(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        public final void eszJ2B0a(String str) {
            Function1 function1 = this.eszJ2B0a;
            this.eszJ2B0a = null;
            if (function1 != null) {
                try {
                    function1.invoke(str);
                } catch (Exception e10) {
                    Ac.HicDZW.zDWsfFRp(e10);
                }
            }
        }

        @Override // net.one97.paytm.passbook.utility.RNKsLmd.MY3jR
        public void onError(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            eszJ2B0a(null);
        }

        @Override // net.one97.paytm.passbook.utility.RNKsLmd.MY3jR
        public void onSuccess(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            eszJ2B0a(data);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ LogoOrder $logoOrder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(LogoOrder logoOrder, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$logoOrder = logoOrder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new SFMiYa(this.$logoOrder, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            LogoOrder logoOrder = this.$logoOrder;
            this.label = 1;
            Object objPIeOLUO0 = rNKsLmd.pIeOLUO0(logoOrder, this);
            return objPIeOLUO0 == coroutine_suspended ? coroutine_suspended : objPIeOLUO0;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super LogoOrder> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public U080F(Continuation<? super U080F> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RNKsLmd.this.jNLC3lHE(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        final /* synthetic */ int $j;
        final /* synthetic */ ArrayList<NameOrder> $nameOrder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(ArrayList<NameOrder> arrayList, int i10, Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
            this.$nameOrder = arrayList;
            this.$j = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VI3TfJlk(this.$nameOrder, this.$j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            String value = this.$nameOrder.get(this.$j).getValue();
            if (value == null) {
                value = "";
            }
            this.label = 1;
            Object objKOOHmYh = rNKsLmd.kOOHmYh(value, "", this);
            return objKOOHmYh == coroutine_suspended ? coroutine_suspended : objKOOHmYh;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ int $j;
        final /* synthetic */ ArrayList<LogoOrder> $logoOrder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(ArrayList<LogoOrder> arrayList, int i10, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$logoOrder = arrayList;
            this.$j = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$logoOrder, this.$j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            String value = this.$logoOrder.get(this.$j).getValue();
            if (value == null) {
                value = "";
            }
            this.label = 1;
            Object objOqgjooY = rNKsLmd.oqgjooY(value, this);
            return objOqgjooY == coroutine_suspended ? coroutine_suspended : objOqgjooY;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY.eszJ2B0a(PassbookCacheDB.INSTANCE.eLbhX59K(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()));
                if (aAnYcstEszJ2B0a != null) {
                    this.label = 1;
                    if (aAnYcstEszJ2B0a.dUI84(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends com.paytm.utility.permission.JQAVH {
        public final /* synthetic */ Function0 eszJ2B0a;

        public XR9Xco(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            String str;
            boolean z10 = false;
            if ((arrayList != null ? arrayList.size() : 0) > 0) {
                if (arrayList != null && (str = (String) arrayList.get(0)) != null && str.equals("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    z10 = true;
                }
                if (z10) {
                    this.eszJ2B0a.invoke();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstEszJ2B0a = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY.eszJ2B0a(PassbookCacheDB.INSTANCE.eLbhX59K(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()));
                if (aAnYcstEszJ2B0a != null) {
                    this.label = 1;
                    if (aAnYcstEszJ2B0a.eLbhX59K(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Gson aB0u11() {
        return new Gson();
    }

    public static final void bJd1xA(TextView textView, Bitmap bitmap, int i10, int i11, float f10, ClickableSpan clickableSpan) {
        int lineCount = textView.getLineCount();
        Layout layout = textView.getLayout();
        if (lineCount > 1) {
            CharSequence text = textView.getText();
            int i12 = lineCount - 1;
            int lineStart = layout.getLineStart(i12);
            int lineEnd = layout.getLineEnd(i12);
            CharSequence text2 = textView.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) text2.subSequence(lineStart, lineEnd).toString()).toString(), new String[]{" "}, false, 0, 6, (Object) null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (listSplit$default.size() == 1) {
                Intrinsics.checkNotNull(text);
                List listSplit$default2 = StringsKt.split$default(StringsKt.trim(text), new String[]{" "}, false, 0, 6, (Object) null);
                int size = listSplit$default2.size();
                for (int i13 = 0; i13 < size; i13++) {
                    if (i13 == listSplit$default2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ("\n" + listSplit$default2.get(i13)));
                    } else {
                        spannableStringBuilder.append((CharSequence) (listSplit$default2.get(i13) + " "));
                    }
                }
                r5PETn(eszJ2B0a, textView, spannableStringBuilder, bitmap, i10, i11, false, false, f10, null, clickableSpan, 128, null);
            }
        }
        net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(textView, false, 1, null);
    }

    public static /* synthetic */ String cn2fu(RNKsLmd rNKsLmd, String str, Context context, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return rNKsLmd.supclA(str, context, str2);
    }

    public static final SimpleDateFormat k85yoboL() {
        return new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    }

    public static /* synthetic */ void r5PETn(RNKsLmd rNKsLmd, TextView textView, SpannableStringBuilder spannableStringBuilder, Bitmap bitmap, int i10, int i11, boolean z10, boolean z11, float f10, String str, ClickableSpan clickableSpan, int i12, Object obj) {
        rNKsLmd.jwHWK(textView, spannableStringBuilder, bitmap, i10, i11, z10, (i12 & 32) != 0 ? true : z11, (i12 & 64) != 0 ? 2.0f : f10, (i12 & 128) != 0 ? "  " : str, (i12 & 256) != 0 ? null : clickableSpan);
    }

    public static final long rrOpSI(String str) {
        Long lM7KrVcu;
        List listSplit$default = str != null ? StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null) : null;
        if (listSplit$default != null) {
            if (listSplit$default.size() == 1) {
                lM7KrVcu = eszJ2B0a.m7KrVcu((String) listSplit$default.get(0), null);
            } else {
                lM7KrVcu = listSplit$default.size() > 1 ? eszJ2B0a.m7KrVcu((String) listSplit$default.get(0), (String) listSplit$default.get(1)) : 0L;
            }
            if (lM7KrVcu != null) {
                return lM7KrVcu.longValue();
            }
        }
        return 0L;
    }

    public static final Uri u4hrVG5i(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return wtGiK9b() ? eszJ2B0a.iQPti(context, bitmap) : eszJ2B0a.yRhi0ouT(context, bitmap);
    }

    public static final boolean wtGiK9b() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public final Mg.LNd998w aNB31q(String str) {
        if (str == null) {
            str = "";
        }
        return new Mg.LNd998w(Yc.W7Cnq5.zDWsfFRp(str));
    }

    public final void ajI4U(PaymentHistoryTransactionItems item, kotlinx.coroutines.QLaNltKD scope, Function0 callback) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (item == null || item.isLogoOrderUpdated()) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, null, null, new JmXmcSi(item, item, callback, null), 3, null);
    }

    public final String akPTh9t() {
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        if ("".length() != 0) {
            return "";
        }
        String strSupclA = p497q7.Lx1jI.supclA(applicationContext);
        return (strSupclA == null || strSupclA.length() == 0) ? p497q7.Lx1jI.jQ1un5PA(applicationContext) : strSupclA;
    }

    public final Pair asrpyB(long j10) {
        Calendar calendarPGHyP = pGHyP(j10);
        long timeInMillis = calendarPGHyP.getTimeInMillis();
        calendarPGHyP.add(2, 1);
        calendarPGHyP.add(14, -1);
        return new Pair(Long.valueOf(timeInMillis), Long.valueOf(calendarPGHyP.getTimeInMillis()));
    }

    public final JSONObject ax4dV(byte[] it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        try {
            return new JSONObject(new String(it2, Charsets.UTF_8));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final String baBvqf(String str, String defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String stringFromGTM = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getStringFromGTM(str, defaultValue);
        return TextUtils.isEmpty(stringFromGTM) ? defaultValue : stringFromGTM;
    }

    public final boolean bsO5Vo(long j10) {
        Date date = new Date(j10);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(BgOcqi.eszJ2B0a.eszJ2B0a());
        Date time = calendar.getTime();
        calendar.add(6, -1);
        Date time2 = calendar.getTime();
        Intrinsics.checkNotNull(time);
        if (n84TFkA9(date, time)) {
            return true;
        }
        Intrinsics.checkNotNull(time2);
        return n84TFkA9(date, time2);
    }

    public final Object bzHsCEa(LogoOrder logoOrder, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.eLbhX59K(), new SFMiYa(logoOrder, null), continuation);
    }

    public final boolean c1pvtY(String str) {
        if (str != null) {
            return StringsKt.startsWith$default(str, "paytmmp://", false, 2, (Object) null) || StringsKt.startsWith$default(str, "http", false, 2, (Object) null) || StringsKt.startsWith$default(str, "www", false, 2, (Object) null);
        }
        return false;
    }

    public final SimpleDateFormat cNOKsX() {
        return (SimpleDateFormat) eLbhX59K.getValue();
    }

    public final void cSo0B(final TextView textView, final Bitmap it2, final int i10, final int i11, final float f10, final ClickableSpan clickableSpan) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(it2, "it");
        net.one97.paytm.passbook.utility.NUIvmoc.rtsRj(textView);
        textView.post(new Runnable() { // from class: net.one97.paytm.passbook.utility.AfGFIA
            @Override // java.lang.Runnable
            public final void run() {
                RNKsLmd.bJd1xA(textView, it2, i10, i11, f10, clickableSpan);
            }
        });
    }

    public final void ceTXybVl() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new W7Cnq5(null), 3, null);
    }

    public final String d3penA() {
        return p497q7.BgOcqi.eLbhX59K(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext());
    }

    public final String dhljW(int i10, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext().getString(i10, text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final Date e13FQ6(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar.getTime();
    }

    public final boolean eImdmIyv(String str) {
        return (str == null || str.length() == 0 || Long.parseLong(str) % ((long) 100) >= ((long) GTMLoader.eszJ2B0a.kOOHmYh())) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: Exception -> 0x019f, TRY_LEAVE, TryCatch #0 {Exception -> 0x019f, blocks: (B:4:0x0013, B:6:0x0019, B:9:0x0021, B:11:0x0027, B:13:0x002d, B:15:0x0051, B:17:0x0057, B:22:0x006d, B:25:0x0074, B:35:0x00a9, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00d0, B:49:0x00e4, B:51:0x00ea, B:54:0x00f8, B:57:0x00ff, B:67:0x0137, B:70:0x0145, B:72:0x014b, B:74:0x0153, B:76:0x015a, B:79:0x016e, B:81:0x0174, B:84:0x0182, B:87:0x018a, B:88:0x019b, B:63:0x0124, B:65:0x012a, B:31:0x0096, B:33:0x009c, B:28:0x007b, B:60:0x0106), top: B:92:0x0013, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7 A[Catch: Exception -> 0x019f, TryCatch #0 {Exception -> 0x019f, blocks: (B:4:0x0013, B:6:0x0019, B:9:0x0021, B:11:0x0027, B:13:0x002d, B:15:0x0051, B:17:0x0057, B:22:0x006d, B:25:0x0074, B:35:0x00a9, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00d0, B:49:0x00e4, B:51:0x00ea, B:54:0x00f8, B:57:0x00ff, B:67:0x0137, B:70:0x0145, B:72:0x014b, B:74:0x0153, B:76:0x015a, B:79:0x016e, B:81:0x0174, B:84:0x0182, B:87:0x018a, B:88:0x019b, B:63:0x0124, B:65:0x012a, B:31:0x0096, B:33:0x009c, B:28:0x007b, B:60:0x0106), top: B:92:0x0013, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:65:0x012a A[Catch: Exception -> 0x019f, TryCatch #0 {Exception -> 0x019f, blocks: (B:4:0x0013, B:6:0x0019, B:9:0x0021, B:11:0x0027, B:13:0x002d, B:15:0x0051, B:17:0x0057, B:22:0x006d, B:25:0x0074, B:35:0x00a9, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00d0, B:49:0x00e4, B:51:0x00ea, B:54:0x00f8, B:57:0x00ff, B:67:0x0137, B:70:0x0145, B:72:0x014b, B:74:0x0153, B:76:0x015a, B:79:0x016e, B:81:0x0174, B:84:0x0182, B:87:0x018a, B:88:0x019b, B:63:0x0124, B:65:0x012a, B:31:0x0096, B:33:0x009c, B:28:0x007b, B:60:0x0106), top: B:92:0x0013, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0137 A[Catch: Exception -> 0x019f, TryCatch #0 {Exception -> 0x019f, blocks: (B:4:0x0013, B:6:0x0019, B:9:0x0021, B:11:0x0027, B:13:0x002d, B:15:0x0051, B:17:0x0057, B:22:0x006d, B:25:0x0074, B:35:0x00a9, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00d0, B:49:0x00e4, B:51:0x00ea, B:54:0x00f8, B:57:0x00ff, B:67:0x0137, B:70:0x0145, B:72:0x014b, B:74:0x0153, B:76:0x015a, B:79:0x016e, B:81:0x0174, B:84:0x0182, B:87:0x018a, B:88:0x019b, B:63:0x0124, B:65:0x012a, B:31:0x0096, B:33:0x009c, B:28:0x007b, B:60:0x0106), top: B:92:0x0013, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0153 A[Catch: Exception -> 0x019f, TryCatch #0 {Exception -> 0x019f, blocks: (B:4:0x0013, B:6:0x0019, B:9:0x0021, B:11:0x0027, B:13:0x002d, B:15:0x0051, B:17:0x0057, B:22:0x006d, B:25:0x0074, B:35:0x00a9, B:40:0x00b9, B:42:0x00bf, B:44:0x00c7, B:46:0x00d0, B:49:0x00e4, B:51:0x00ea, B:54:0x00f8, B:57:0x00ff, B:67:0x0137, B:70:0x0145, B:72:0x014b, B:74:0x0153, B:76:0x015a, B:79:0x016e, B:81:0x0174, B:84:0x0182, B:87:0x018a, B:88:0x019b, B:63:0x0124, B:65:0x012a, B:31:0x0096, B:33:0x009c, B:28:0x007b, B:60:0x0106), top: B:92:0x0013, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x016c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0180 A[ADDED_TO_REGION] */
    public final boolean eTQUrp(UthFilter uthFilter, Context context, Function1 callback) throws ParseException {
        String startDate;
        Date time;
        boolean z10;
        Date date;
        boolean z11;
        boolean z12;
        Date date2;
        Long fromDateInEpochMillis;
        long jLongValue;
        Long fromDateInEpochMillis2;
        long jLongValue2;
        Long fromDateInEpochMillis3;
        DateRange dateRange;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (uthFilter != null) {
            try {
                DateRange dateRange2 = uthFilter.getDateRange();
                if (dateRange2 != null) {
                    startDate = dateRange2.getStartDate();
                } else {
                    startDate = null;
                }
            } catch (Exception unused) {
                callback.invoke(new DateRange(null, null, context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter), null, 11, null));
                return false;
            }
        } else {
            startDate = null;
        }
        String endDate = (uthFilter == null || (dateRange = uthFilter.getDateRange()) == null) ? null : dateRange.getEndDate();
        DateRange dateRange3 = new DateRange(null, null, null, null, 15, null);
        cNOKsX().setLenient(false);
        Date dateE13FQ6 = e13FQ6(new Date(BgOcqi.eszJ2B0a.eszJ2B0a()));
        if (uthFilter == null || (fromDateInEpochMillis3 = uthFilter.getFromDateInEpochMillis()) == null) {
            time = null;
        } else {
            long jLongValue3 = fromDateInEpochMillis3.longValue();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLongValue3);
            time = calendar.getTime();
        }
        if (startDate != null && startDate.length() != 0 && uTIfLNK0(startDate)) {
            try {
                date = cNOKsX().parse(startDate + " 00:00:00");
                z10 = true;
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                z10 = true;
                date = null;
            }
            if (date == null) {
                dateRange3.setStartDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
                z10 = false;
            }
            if (time != null && date != null && date.before(time)) {
                int i10 = net.one97.paytm.passbook.Gyx10a.passbook_date_error_before_allowed;
                fromDateInEpochMillis2 = uthFilter.getFromDateInEpochMillis();
                if (fromDateInEpochMillis2 != null) {
                    jLongValue2 = fromDateInEpochMillis2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                dateRange3.setStartDateError(context.getString(i10, p497q7.Lx1jI.k1RnCK1W(jLongValue2, "d MMM yyyy")));
                z10 = false;
            }
            if (dateE13FQ6 == null && date != null && date.after(dateE13FQ6)) {
                dateRange3.setStartDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_date_error_after_today));
                z11 = false;
            } else {
                z11 = z10;
            }
            if (endDate == null && endDate.length() != 0 && uTIfLNK0(endDate)) {
                try {
                    boolean z13 = z11;
                    date2 = cNOKsX().parse(endDate + " 00:00:00");
                    z12 = z13;
                } catch (Exception e11) {
                    Ac.HicDZW.zDWsfFRp(e11);
                    z12 = z11;
                    date2 = null;
                }
                if (date2 == null) {
                    dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
                    z12 = false;
                }
                if (time != null && date2 != null && date2.before(time)) {
                    int i11 = net.one97.paytm.passbook.Gyx10a.passbook_date_error_before_allowed;
                    fromDateInEpochMillis = uthFilter.getFromDateInEpochMillis();
                    if (fromDateInEpochMillis != null) {
                        jLongValue = fromDateInEpochMillis.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    dateRange3.setEndDateError(context.getString(i11, p497q7.Lx1jI.k1RnCK1W(jLongValue, "d MMM yyyy")));
                    z12 = false;
                }
                if (dateE13FQ6 != null && date2 != null && date2.after(dateE13FQ6)) {
                    dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_date_error_after_today));
                    z12 = false;
                }
                if (date2 != null && date != null && date.after(date2) && z12) {
                    int i12 = net.one97.paytm.passbook.Gyx10a.passbook_date_range_error;
                    dateRange3.setStartDateError(context.getString(i12));
                    dateRange3.setEndDateError(context.getString(i12));
                    z12 = false;
                }
                callback.invoke(dateRange3);
                return z12;
            }
            dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
            z12 = false;
            date2 = null;
            if (date2 == null) {
                dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
                z12 = false;
            }
            if (time != null) {
                int i13 = net.one97.paytm.passbook.Gyx10a.passbook_date_error_before_allowed;
                fromDateInEpochMillis = uthFilter.getFromDateInEpochMillis();
                if (fromDateInEpochMillis != null) {
                    jLongValue = fromDateInEpochMillis.longValue();
                } else {
                    jLongValue = 0;
                }
                dateRange3.setEndDateError(context.getString(i13, p497q7.Lx1jI.k1RnCK1W(jLongValue, "d MMM yyyy")));
                z12 = false;
            }
            if (dateE13FQ6 != null) {
                dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_date_error_after_today));
                z12 = false;
            }
            if (date2 != null) {
                int i14 = net.one97.paytm.passbook.Gyx10a.passbook_date_range_error;
                dateRange3.setStartDateError(context.getString(i14));
                dateRange3.setEndDateError(context.getString(i14));
                z12 = false;
            }
            callback.invoke(dateRange3);
            return z12;
        }
        dateRange3.setStartDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
        z10 = false;
        date = null;
        if (date == null) {
            dateRange3.setStartDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
            z10 = false;
        }
        if (time != null) {
            int i15 = net.one97.paytm.passbook.Gyx10a.passbook_date_error_before_allowed;
            fromDateInEpochMillis2 = uthFilter.getFromDateInEpochMillis();
            if (fromDateInEpochMillis2 != null) {
                jLongValue2 = fromDateInEpochMillis2.longValue();
            } else {
                jLongValue2 = 0;
            }
            dateRange3.setStartDateError(context.getString(i15, p497q7.Lx1jI.k1RnCK1W(jLongValue2, "d MMM yyyy")));
            z10 = false;
        }
        if (dateE13FQ6 == null) {
            z11 = z10;
        } else {
            z11 = z10;
        }
        if (endDate == null) {
            dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
            z12 = false;
            date2 = null;
        } else {
            dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
            z12 = false;
            date2 = null;
        }
        if (date2 == null) {
            dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_error_date_filter));
            z12 = false;
        }
        if (time != null) {
            int i16 = net.one97.paytm.passbook.Gyx10a.passbook_date_error_before_allowed;
            fromDateInEpochMillis = uthFilter.getFromDateInEpochMillis();
            if (fromDateInEpochMillis != null) {
                jLongValue = fromDateInEpochMillis.longValue();
            } else {
                jLongValue = 0;
            }
            dateRange3.setEndDateError(context.getString(i16, p497q7.Lx1jI.k1RnCK1W(jLongValue, "d MMM yyyy")));
            z12 = false;
        }
        if (dateE13FQ6 != null) {
            dateRange3.setEndDateError(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_date_error_after_today));
            z12 = false;
        }
        if (date2 != null) {
            int i17 = net.one97.paytm.passbook.Gyx10a.passbook_date_range_error;
            dateRange3.setStartDateError(context.getString(i17));
            dateRange3.setEndDateError(context.getString(i17));
            z12 = false;
        }
        callback.invoke(dateRange3);
        return z12;
    }

    public final void egsKh() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new XbU7b(null), 3, null);
    }

    public final boolean elpzZmY(String str) {
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        return Intrinsics.areEqual(string, "91") || Intrinsics.areEqual(string, "+91");
    }

    public final Bitmap f4bPf(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri == null) {
            return null;
        }
        try {
            return BitmapFactory.decodeStream(context.getContentResolver().openInputStream(uri));
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final SimpleDateFormat fIz14cTt(String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        p497q7.BgOcqi.qLLw0g(applicationContext, p497q7.BgOcqi.eLbhX59K(applicationContext));
        return new SimpleDateFormat(pattern, new Locale(p497q7.BgOcqi.eszJ2B0a()));
    }

    public final String fk0tr(String str) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(URLDecoder.decode(str, StandardCharsets.UTF_8.toString()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Object obj = str;
        if (!Result.m435isFailureimpl(objM429constructorimpl)) {
            obj = objM429constructorimpl;
        }
        return (String) obj;
    }

    public final AAnYcst gA0EO(String str) {
        return Intrinsics.areEqual(str, p497q7.SFMiYa.CHANNELS_MERCHANT_TYPE) ? AAnYcst.MY3jR.eszJ2B0a : AAnYcst.C1794AAnYcst.eszJ2B0a;
    }

    public final void gGesuy64(TextView textView, String str, Bitmap bitmap, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  ");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, i10, i10);
        spannableStringBuilder.setSpan(new p293jh.AAnYcst(bitmapDrawable, textView, z10, false, 0.0f, 24, null), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
        textView.setText(spannableStringBuilder);
    }

    public final String gOqrBax(long j10) {
        return "Last Updated " + ((Object) DateUtils.getRelativeTimeSpanString(j10, BgOcqi.eszJ2B0a.eszJ2B0a(), 1000L, 262144));
    }

    public final String gbFHS2(int i10) {
        char[] chars = Character.toChars(i10);
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
        return new String(chars);
    }

    public final void h50zL1N(PaymentHistoryTransactionItems paymentHistoryTransactionItems, String str) {
        try {
            String narration = paymentHistoryTransactionItems.getNarration();
            if (narration != null && narration.length() != 0) {
                str = paymentHistoryTransactionItems.getNarration();
            }
            Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal != null) {
                uthLocal.wtGiK9b(str);
                net.one97.paytm.passbook.utility.AAnYcst aAnYcst = net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a;
                if (str == null) {
                    str = "";
                }
                uthLocal.nyeBEo(aAnYcst.zDWsfFRp(str));
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final boolean hFmLjv(String str) {
        boolean z10;
        Iterator it2 = StringsKt.split$default((CharSequence) GTMLoader.eszJ2B0a.d3penA(), new String[]{","}, false, 0, 6, (Object) null).iterator();
        while (true) {
            z10 = false;
            if (!it2.hasNext()) {
                break;
            }
            String str2 = (String) it2.next();
            if (str != null) {
                z10 = true;
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) StringsKt.trim((CharSequence) str2).toString(), false, 2, (Object) null)) {
                    break;
                }
            }
        }
        return z10;
    }

    public final void hOK23P5(PaymentHistoryTransactionItems item, kotlinx.coroutines.QLaNltKD scope, Function0 callback) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (item != null) {
            String narration = item.getNarration();
            if (narration == null || narration.length() == 0) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, null, null, new GU39Hcg(item, item, callback, null), 3, null);
            }
        }
    }

    public final String htsFy(int i10) {
        String string = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext().getString(i10);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final Uri iQPti(Context context, Bitmap bitmap) throws IOException {
        String str = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_title) + BgOcqi.eszJ2B0a.eszJ2B0a() + ".png";
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/png");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        contentValues.put("is_pending", (Integer) 1);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        OutputStream outputStreamOpenOutputStream = uriInsert != null ? contentResolver.openOutputStream(uriInsert) : null;
        if (outputStreamOpenOutputStream != null) {
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, outputStreamOpenOutputStream);
                CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, th2);
                    throw th3;
                }
            }
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.flush();
        }
        if (outputStreamOpenOutputStream != null) {
            outputStreamOpenOutputStream.close();
        }
        contentValues.clear();
        contentValues.put("is_pending", (Integer) 0);
        if (uriInsert != null) {
            contentResolver.update(uriInsert, contentValues, null, null);
        }
        return uriInsert;
    }

    public final void ixFdeR(TextView textView, String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (str != null) {
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(textView, false, 1, null);
            textView.setText(StringsKt.trim((CharSequence) str).toString());
            textView.setContentDescription(net.one97.paytm.passbook.utility.AAnYcst.eszJ2B0a.zDWsfFRp(str));
        }
    }

    public final boolean jAM6dcNA(List first, List second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.size() != second.size()) {
            return false;
        }
        List<Pair> listZip = CollectionsKt.zip(first, second);
        if ((listZip instanceof Collection) && listZip.isEmpty()) {
            return true;
        }
        for (Pair pair : listZip) {
            if (!Intrinsics.areEqual(pair.component1(), pair.component2())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0067 -> B:66:0x00fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0073 -> B:66:0x00fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0086 -> B:66:0x00fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008e -> B:66:0x00fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00b5 -> B:66:0x00fe). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00d2 -> B:50:0x00d5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x00f6 -> B:66:0x00fe). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:43:0x00b1
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object jNLC3lHE(java.util.ArrayList r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.utility.RNKsLmd.jNLC3lHE(java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void jQ1un5PA(boolean z10) {
        aXYSYCVY = z10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    public final String jdF33N(Context context, String str) {
        String strReplace$default;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && (strReplace$default = StringsKt.replace$default(str, ",", "", false, 4, (Object) null)) != null) {
            String str3 = null;
            if (strReplace$default.length() <= 0) {
                strReplace$default = null;
            }
            if (strReplace$default != null) {
                if (!net.one97.paytm.passbook.utility.NUIvmoc.oZ7qYn(strReplace$default)) {
                    str2 = "";
                } else if (new BigDecimal(strReplace$default).compareTo(BigDecimal.valueOf(0L)) == 0) {
                    String strOZ7qYn = eszJ2B0a.oZ7qYn(new BigDecimal(strReplace$default), context);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String string = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_amount_in_words);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str4 = String.format(string, Arrays.copyOf(new Object[]{"Zero"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    str2 = strOZ7qYn + str4;
                } else {
                    Double doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
                    if (doubleOrNull == null || doubleOrNull.toString() == null) {
                        str2 = "";
                    } else {
                        BigDecimal scale = new BigDecimal(strReplace$default).setScale(2, RoundingMode.DOWN);
                        if ((scale.compareTo(BigDecimal.valueOf(0.0d)) != 0 ? scale : null) != null) {
                            RNKsLmd rNKsLmd = eszJ2B0a;
                            Intrinsics.checkNotNull(scale);
                            String strOZ7qYn2 = rNKsLmd.oZ7qYn(scale, context);
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            String string2 = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_amount_in_words);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            PGzD6265 pGzD6265 = PGzD6265.eszJ2B0a;
                            String string3 = scale.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            String str5 = String.format(string2, Arrays.copyOf(new Object[]{pGzD6265.eLbhX59K(string3)}, 1));
                            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                            str3 = strOZ7qYn2 + str5;
                        }
                        if (str3 == null) {
                            str2 = "";
                        } else {
                            str2 = str3;
                        }
                    }
                }
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return "";
    }

    public final void jwHWK(TextView textView, SpannableStringBuilder builder, Bitmap bitmap, int i10, int i11, boolean z10, boolean z11, float f10, String textAndImageSpacing, ClickableSpan clickableSpan) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(textAndImageSpacing, "textAndImageSpacing");
        builder.append((CharSequence) textAndImageSpacing);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmap);
        bitmapDrawable.setBounds(0, 0, i10, i11);
        builder.setSpan(new p293jh.AAnYcst(bitmapDrawable, textView, z10, z11, f10), builder.length() - 1, builder.length(), 33);
        if (clickableSpan != null) {
            builder.setSpan(clickableSpan, builder.length() - 1, builder.length(), 33);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        textView.setText(builder);
    }

    public final JsonObject k1RnCK1W(PaymentHistoryTransactionItems txn) {
        JsonObject jsonObjectRtsRj;
        Intrinsics.checkNotNullParameter(txn, "txn");
        return (!GTMLoader.eszJ2B0a.lLajV96G() || (jsonObjectRtsRj = p477pi.HicDZW.eszJ2B0a.rtsRj()) == null) ? zPJpxWz(txn) : jsonObjectRtsRj;
    }

    public final Object kOOHmYh(String str, String str2, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (str == null || str.length() == 0) {
            safeContinuation.resumeWith(Result.m429constructorimpl(""));
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new Gyx10a(str, safeContinuation, str2, null), 3, null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Long m7KrVcu(String dateValue, String str) {
        Date date;
        Intrinsics.checkNotNullParameter(dateValue, "dateValue");
        if (str != null) {
            try {
                if (str.length() == 0) {
                    date = new SimpleDateFormat("yyyy-MM-dd").parse(dateValue);
                } else {
                    date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateValue + " " + str);
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10.fillInStackTrace());
                return 0L;
            }
        } else {
            date = new SimpleDateFormat("yyyy-MM-dd").parse(dateValue);
        }
        if (date != null) {
            return Long.valueOf(date.getTime());
        }
        return null;
    }

    public final boolean mK94T(String str) {
        try {
            cNOKsX().setLenient(false);
            SimpleDateFormat simpleDateFormatCNOKsX = cNOKsX();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(" 00:00:00.000 Z");
            return (str == null || str.length() == 0 || !uTIfLNK0(str) || simpleDateFormatCNOKsX.parse(sb2.toString()) == null) ? false : true;
        } catch (Exception unused) {
        }
    }

    public final boolean mTWLV(HashMap map) {
        CharSequence charSequence;
        CharSequence charSequence2;
        return (!Intrinsics.areEqual("MERCHANT", map.get("type")) || (charSequence = (CharSequence) map.getOrDefault("identifier", "")) == null || charSequence.length() == 0 || (charSequence2 = (CharSequence) map.getOrDefault("name", "")) == null || charSequence2.length() == 0) ? false : true;
    }

    public final Bitmap myMyVU(Context context, int i10) {
        Drawable drawableOsx7Pl0E;
        if (context == null || (drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10)) == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableOsx7Pl0E.getIntrinsicWidth(), drawableOsx7Pl0E.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableOsx7Pl0E.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableOsx7Pl0E.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final boolean n84TFkA9(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public final void nZaGFW(Context context, String str, String str2) {
        if (context == null || str == null || str2 == null) {
            return;
        }
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        ClipData clipDataNewPlainText = ClipData.newPlainText("label", str);
        if (clipDataNewPlainText == null) {
            return;
        }
        try {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        } catch (SecurityException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        net.one97.paytm.passbook.utility.NUIvmoc.jNLC3lHE(context, str2);
    }

    public final boolean nyeBEo(String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        try {
            return URLUtil.isValidUrl(urlString) && Patterns.WEB_URL.matcher(urlString).matches();
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return false;
        }
    }

    public final Object oFBLnx7(Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        rfq3aa8.aXYSYCVY(new O5Z56VT6(vI3TfJlk));
        vI3TfJlk.wtGiK9b(new AXWzg4r(rfq3aa8));
        try {
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getUserName(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), rfq3aa8);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10.fillInStackTrace());
            rfq3aa8.aXYSYCVY(null);
            if (vI3TfJlk.isActive()) {
                vI3TfJlk.resumeWith(Result.m429constructorimpl(null));
            }
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void oG3PNj(Activity activity, Function0 granted, Function0 denied) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(granted, "granted");
        Intrinsics.checkNotNullParameter(denied, "denied");
        com.paytm.utility.permission.VVpVRy.osx7Pl0E(activity, "android.permission.POST_NOTIFICATIONS", com.paytm.utility.permission.VVpVRy.MY3jR.DEFAULT, "Passbook", activity.getLocalClassName(), "", new LksRT6(granted, denied));
    }

    public final String oZ7qYn(BigDecimal bigDecimal, Context context) {
        Intrinsics.checkNotNullParameter(bigDecimal, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (bigDecimal.compareTo(BigDecimal.valueOf(0L)) == 0) {
            String string = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_word_rupee);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (bigDecimal.compareTo(BigDecimal.valueOf(-0.99d)) >= 0 && bigDecimal.compareTo(BigDecimal.valueOf(0.99d)) <= 0) {
            return "";
        }
        if (bigDecimal.compareTo(BigDecimal.valueOf(-1.0d)) == 0 || bigDecimal.compareTo(BigDecimal.valueOf(1.0d)) == 0) {
            String string2 = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_word_rupee);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String string3 = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_word_rupees);
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    public final void oZuW0(Context mContext, Uri uri, String text, int i10, String title) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(title, "title");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.SUBJECT", i10);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.putExtra("android.intent.extra.TEXT", text);
        Intent intentCreateChooser = Intent.createChooser(intent, title);
        if (intentCreateChooser.resolveActivity(mContext.getPackageManager()) != null) {
            mContext.startActivity(intentCreateChooser);
        } else {
            Toast.makeText(mContext, mContext.getString(net.one97.paytm.passbook.Gyx10a.passbook_no_app_found), 1).show();
        }
    }

    public final Object oqgjooY(String str, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (str == null || str.length() == 0) {
            safeContinuation.resumeWith(Result.m429constructorimpl(""));
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new NUIvmoc(str, safeContinuation, null), 3, null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final boolean oyaOvpOs(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final Calendar pGHyP(long j10) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
        return calendar;
    }

    public final Object pIeOLUO0(LogoOrder logoOrder, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()), logoOrder.getValue(), null, 2, null).aXYSYCVY().gbFHS2(null, new Jg4Z0Io9(vI3TfJlk, logoOrder));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final int pXVfQS(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1149187101) {
                if (iHashCode != 35394935) {
                    if (iHashCode == 2066319421 && str.equals("FAILED")) {
                        return net.one97.paytm.passbook.SFMiYa.failed_themed;
                    }
                } else if (str.equals("PENDING")) {
                    return net.one97.paytm.passbook.SFMiYa.pb_status_pending_v2;
                }
            } else if (str.equals("SUCCESS")) {
                return net.one97.paytm.passbook.SFMiYa.success_themed;
            }
        }
        return net.one97.paytm.passbook.SFMiYa.pb_status_pending_v2;
    }

    public final Object pfHToxF(TextView textView, SpannableStringBuilder spannableStringBuilder, Bitmap bitmap, int i10, int i11, boolean z10, boolean z11, float f10, String str, boolean z12, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        spannableStringBuilder.append((CharSequence) str);
        Resources resources = textView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
        if (z12) {
            float f11 = i11;
            int iCoerceIn = RangesKt.coerceIn((int) (textView.getResources().getConfiguration().fontScale * f11), (int) (0.7f * f11), (int) (f11 * 1.5f));
            bitmapDrawable.setBounds(0, 0, (bitmapDrawable.getIntrinsicWidth() * iCoerceIn) / bitmapDrawable.getIntrinsicHeight(), iCoerceIn);
        } else {
            bitmapDrawable.setBounds(0, 0, i10, i11);
        }
        spannableStringBuilder.setSpan(new p293jh.AAnYcst(bitmapDrawable, textView, z10, z11, f10), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
        if (vI3TfJlk.isActive()) {
            vI3TfJlk.resumeWith(Result.m429constructorimpl(spannableStringBuilder));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void pjLCAo(String tagName, long j10, String source, FragmentActivity activity) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(activity, "activity");
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        if (gTMLoader.zqwV0() && gTMLoader.kuaYnerb().length() > 0) {
            try {
                tagName = URLEncoder.encode(tagName, StandardCharsets.UTF_8.toString());
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(GTMLoader.eszJ2B0a.kuaYnerb() + "&tagName=" + tagName + "&txnDate=" + j10 + "&source=" + source, activity);
            return;
        }
        if (!gTMLoader.sjlceay() || gTMLoader.e0iijGfH().length() == 0) {
            Intent intent = new Intent(activity, (Class<?>) SearchTransactionHistory.class);
            intent.putExtra("uthTransactionTagFilter", tagName);
            activity.startActivity(intent);
            return;
        }
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(gTMLoader.e0iijGfH() + gTMLoader.fJF5ikJ() + URLEncoder.encode(tagName, "UTF-8"), activity);
    }

    public final void pv6OM(Activity activity, Function0 executeRunnable) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(executeRunnable, "executeRunnable");
        if (wtGiK9b()) {
            executeRunnable.invoke();
        } else {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(activity, "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, "Passbook", activity.getLocalClassName(), "", new XR9Xco(executeRunnable));
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dc A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:8:0x000e, B:10:0x0015, B:11:0x0019, B:13:0x001e, B:16:0x0028, B:18:0x0038, B:23:0x0052, B:25:0x0058, B:22:0x0049, B:26:0x0087, B:38:0x00dc, B:40:0x00e2, B:43:0x00e9, B:49:0x00fe, B:51:0x0104, B:44:0x00ee, B:46:0x00f4, B:48:0x00fa, B:29:0x0091, B:32:0x009b, B:34:0x00a1, B:35:0x00d3, B:52:0x0133), top: B:56:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:8:0x000e, B:10:0x0015, B:11:0x0019, B:13:0x001e, B:16:0x0028, B:18:0x0038, B:23:0x0052, B:25:0x0058, B:22:0x0049, B:26:0x0087, B:38:0x00dc, B:40:0x00e2, B:43:0x00e9, B:49:0x00fe, B:51:0x0104, B:44:0x00ee, B:46:0x00f4, B:48:0x00fa, B:29:0x0091, B:32:0x009b, B:34:0x00a1, B:35:0x00d3, B:52:0x0133), top: B:56:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:8:0x000e, B:10:0x0015, B:11:0x0019, B:13:0x001e, B:16:0x0028, B:18:0x0038, B:23:0x0052, B:25:0x0058, B:22:0x0049, B:26:0x0087, B:38:0x00dc, B:40:0x00e2, B:43:0x00e9, B:49:0x00fe, B:51:0x0104, B:44:0x00ee, B:46:0x00f4, B:48:0x00fa, B:29:0x0091, B:32:0x009b, B:34:0x00a1, B:35:0x00d3, B:52:0x0133), top: B:56:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fa A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:8:0x000e, B:10:0x0015, B:11:0x0019, B:13:0x001e, B:16:0x0028, B:18:0x0038, B:23:0x0052, B:25:0x0058, B:22:0x0049, B:26:0x0087, B:38:0x00dc, B:40:0x00e2, B:43:0x00e9, B:49:0x00fe, B:51:0x0104, B:44:0x00ee, B:46:0x00f4, B:48:0x00fa, B:29:0x0091, B:32:0x009b, B:34:0x00a1, B:35:0x00d3, B:52:0x0133), top: B:56:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0104 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:8:0x000e, B:10:0x0015, B:11:0x0019, B:13:0x001e, B:16:0x0028, B:18:0x0038, B:23:0x0052, B:25:0x0058, B:22:0x0049, B:26:0x0087, B:38:0x00dc, B:40:0x00e2, B:43:0x00e9, B:49:0x00fe, B:51:0x0104, B:44:0x00ee, B:46:0x00f4, B:48:0x00fa, B:29:0x0091, B:32:0x009b, B:34:0x00a1, B:35:0x00d3, B:52:0x0133), top: B:56:0x000e }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void pwNLHN6(PaymentHistoryTransactionItems paymentHistoryTransactionItems, LogoOrder logoOrder) {
        Mg.Jg4Z0Io9 uthLocal;
        String name;
        SecondPartyInfo secondPartyInfo;
        String narration;
        Mg.Jg4Z0Io9 uthLocal2;
        if (paymentHistoryTransactionItems != null) {
            paymentHistoryTransactionItems.setLogoOrderUpdated(true);
        }
        if (logoOrder == null || paymentHistoryTransactionItems == null) {
            return;
        }
        try {
            String type = logoOrder.getType();
            Mg.Jg4Z0Io9 jg4Z0Io9AXYSYCVY = null;
            if (type != null) {
                switch (type.hashCode()) {
                    case -1838656495:
                        if (type.equals("STRING")) {
                            name = logoOrder.getName();
                            if (name != null || name.length() == 0) {
                                secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
                                if (secondPartyInfo != null || (narration = secondPartyInfo.getName()) == null) {
                                    narration = paymentHistoryTransactionItems.getNarration();
                                }
                            } else {
                                narration = logoOrder.getName();
                            }
                            uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal2 != null) {
                                jg4Z0Io9AXYSYCVY = Mg.Jg4Z0Io9.aXYSYCVY(uthLocal2, null, null, null, null, null, null, null, null, logoOrder.getValue(), eszJ2B0a.aNB31q(narration), null, null, null, null, null, null, null, null, false, false, null, 2096383, null);
                            }
                        }
                        break;
                    case 84303:
                        if (type.equals(PassbookAppUtils.TYPE_URL) && (uthLocal = paymentHistoryTransactionItems.getUthLocal()) != null) {
                            jg4Z0Io9AXYSYCVY = Mg.Jg4Z0Io9.aXYSYCVY(uthLocal, null, null, null, null, null, null, null, logoOrder.getValue(), null, null, Boolean.valueOf(logoOrder.isAspectRatioMatched()), null, null, null, null, null, null, null, false, false, null, 2095999, null);
                        }
                        break;
                    case 815268622:
                        if (type.equals(PassbookAppUtils.TYPE_CONTACT_INITIALS)) {
                            name = logoOrder.getName();
                            if (name != null) {
                                secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
                                if (secondPartyInfo != null) {
                                    narration = paymentHistoryTransactionItems.getNarration();
                                } else {
                                    narration = paymentHistoryTransactionItems.getNarration();
                                }
                            } else {
                                secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
                                if (secondPartyInfo != null) {
                                    narration = paymentHistoryTransactionItems.getNarration();
                                } else {
                                    narration = paymentHistoryTransactionItems.getNarration();
                                }
                            }
                            uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal2 != null) {
                                jg4Z0Io9AXYSYCVY = Mg.Jg4Z0Io9.aXYSYCVY(uthLocal2, null, null, null, null, null, null, null, null, logoOrder.getValue(), eszJ2B0a.aNB31q(narration), null, null, null, null, null, null, null, null, false, false, null, 2096383, null);
                            }
                        }
                        break;
                    case 1876124183:
                        if (type.equals(PassbookAppUtils.TYPE_PHONENUMBER)) {
                            Object objValueOf = !eszJ2B0a.nyeBEo(String.valueOf(logoOrder.getValue())) ? Uri.parse(String.valueOf(logoOrder.getValue())) : String.valueOf(logoOrder.getValue());
                            Mg.Jg4Z0Io9 uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal3 != null) {
                                jg4Z0Io9AXYSYCVY = Mg.Jg4Z0Io9.aXYSYCVY(uthLocal3, null, null, null, null, null, null, null, objValueOf, null, null, Boolean.valueOf(logoOrder.isAspectRatioMatched()), null, null, null, null, null, null, null, false, false, null, 2095999, null);
                            }
                        }
                        break;
                }
            }
            paymentHistoryTransactionItems.setUthLocal(jg4Z0Io9AXYSYCVY);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final boolean q1ORKN(String str, Integer num) {
        if (str == null || num == null || num.intValue() != 200) {
            return false;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 1596858) {
            return str.equals("4020");
        }
        if (iHashCode != 1596867) {
            return iHashCode == 1596889 && str.equals("4030");
        }
        return str.equals("4029");
    }

    public final ArrayList qCP0O(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_upi_send_money);
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        return CollectionsKt.arrayListOf(new UpiBannerItem(string, gTMLoader.fxjjp3L(), "https://assetscdn1.paytm.com/images/catalog/view_item/988907/1641912345380.png", context.getDrawable(net.one97.paytm.passbook.SFMiYa.ic_sendmoney)), new UpiBannerItem(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_upi_receive_money), gTMLoader.mO2eijT(), "https://assetscdn1.paytm.com/images/catalog/view_item/988908/1641912309262.png", context.getDrawable(net.one97.paytm.passbook.SFMiYa.pb_requestmoney)), new UpiBannerItem(context.getString(net.one97.paytm.passbook.Gyx10a.passbook_upi_pl), gTMLoader.znIff(), "https://assetscdn1.paytm.com/images/catalog/view_item/988909/1642143381725.png", context.getDrawable(net.one97.paytm.passbook.SFMiYa.pb_personal_loan)));
    }

    public final long qLLw0g(long j10, long j11) {
        return Math.abs(j10 - j11) / ((long) 60000);
    }

    public final String rCZ0V(String str, String str2) {
        return (str == null || str.length() == 0) ? str2 : str;
    }

    public final void rD35B(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            net.one97.paytm.passbook.utility.NUIvmoc.eImdmIyv(view, false, 1, null);
        }
    }

    public final void rE2D9ww(Context context, String imageUrl, LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), imageUrl, null, 2, null).aXYSYCVY().gbFHS2(null, new H8UuVVi(linearLayoutCompat, appCompatImageView));
    }

    public final boolean rJCQt16(HashMap map) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        return ((!Intrinsics.areEqual("VPA", map.get("type")) && !Intrinsics.areEqual("VPAM", map.get("type"))) || (charSequence = (CharSequence) map.getOrDefault("identifier", "")) == null || charSequence.length() == 0 || (charSequence2 = (CharSequence) map.getOrDefault("vpa", "")) == null || charSequence2.length() == 0 || (charSequence3 = (CharSequence) map.getOrDefault(p524r4.HicDZW.KEY_TXN_CATEGORY, "")) == null || charSequence3.length() == 0) ? false : true;
    }

    public final void rjljd6i(String str, TextView cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Context context = cta.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        cta.setTextAppearance(UvR31Td.rjljd6i(context, net.one97.paytm.passbook.Bv3FS.paytmTextAppearanceBodySemiBold));
        Context context2 = cta.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        cta.setTextColor(UvR31Td.dUI84(context2, net.one97.paytm.passbook.Bv3FS.textPrimaryStrong));
        if (!Intrinsics.areEqual(str, PassbookAppUtils.CTA_PRIMARY)) {
            if (Intrinsics.areEqual(str, PassbookAppUtils.CTA_SECONDARY)) {
                cta.setBackground(cta.getContext().getDrawable(net.one97.paytm.passbook.SFMiYa.bg_mt_secondary_btn));
            }
        } else {
            Context context3 = cta.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            cta.setTextColor(UvR31Td.dUI84(context3, net.one97.paytm.passbook.Bv3FS.textUniversalStrong));
            cta.setBackground(cta.getContext().getDrawable(net.one97.paytm.passbook.SFMiYa.bg_mt_primary_btn));
        }
    }

    public final boolean rtsRj(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (net.one97.paytm.passbook.utility.NUIvmoc.wtGiK9b(activity)) {
            return true;
        }
        net.one97.paytm.passbook.utility.JQAVH.rtsRj.xAtQNfA(activity);
        return false;
    }

    public final void rxiMtKDl(Q5YIo.MY3jR uthLoggingParams) {
        Intrinsics.checkNotNullParameter(uthLoggingParams, "uthLoggingParams");
        uthLoggingParams.dUI84();
        uthLoggingParams.aXYSYCVY();
        uthLoggingParams.eLbhX59K();
        uthLoggingParams.zDWsfFRp();
        Q5YIo.eszJ2B0a.eszJ2B0a(uthLoggingParams);
    }

    public final boolean sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return eImdmIyv(p497q7.Lx1jI.mdZSo(context));
    }

    public final String sVizei(AAnYcst aAnYcst, Integer num, Integer num2) {
        if (aAnYcst == null || num2 == null || num == null) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(BgOcqi.eszJ2B0a.eszJ2B0a());
        int iIntValue = num2.intValue();
        Intrinsics.checkNotNull(calendar);
        long jWZvYQ = wZvYQ(aAnYcst, iIntValue, calendar);
        return wZvYQ(aAnYcst, num.intValue(), calendar) + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + jWZvYQ;
    }

    public final Map sgCXktTD(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            Iterator it2 = StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it2.hasNext()) {
                List listSplit$default = StringsKt.split$default((CharSequence) it2.next(), new String[]{p497q7.SFMiYa.EQUAL_TO}, false, 2, 2, (Object) null);
                if (listSplit$default.size() == 2) {
                    linkedHashMap.put((String) listSplit$default.get(0), eszJ2B0a.fk0tr((String) listSplit$default.get(1)));
                }
            }
        }
        return linkedHashMap;
    }

    public final ChatUserType sgXstV(HashMap map) {
        if (yxejkub(map)) {
            return ChatUserType.CUSTOMER;
        }
        if (mTWLV(map)) {
            return ChatUserType.MERCHANT;
        }
        if (rJCQt16(map)) {
            return ChatUserType.VPA;
        }
        if (uYRSwDm(map)) {
            return ChatUserType.BANK;
        }
        return null;
    }

    public final String supclA(String str, Context context, String str2) {
        String strOsx7Pl0E;
        String str3;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Double doubleOrNull = StringsKt.toDoubleOrNull(str);
        if (doubleOrNull != null && (strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(doubleOrNull.doubleValue())) != null) {
            if (str2 != null && str2.length() != 0) {
                str3 = str2 + strOsx7Pl0E;
            } else if (context != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string = context.getString(net.one97.paytm.passbook.Gyx10a.passbook_currency_conversion_rupee_symbol);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                str3 = String.format(string, Arrays.copyOf(new Object[]{strOsx7Pl0E}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            } else {
                str3 = str;
            }
            if (str3 != null) {
                return str3;
            }
        }
        return str;
    }

    public final boolean sxIF4R1() {
        return aXYSYCVY;
    }

    public final Pair tV9jQB5(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        MatchResult matchResultFind$default = Regex.find$default(new Regex("(m):(\\d+)-(\\d+)"), input, 0, 2, null);
        if (matchResultFind$default != null) {
            String str = matchResultFind$default.getGroupValues().get(1);
            int i10 = Integer.parseInt(matchResultFind$default.getGroupValues().get(2));
            int i11 = Integer.parseInt(matchResultFind$default.getGroupValues().get(3));
            if (i11 < i10) {
                return TuplesKt.to(gA0EO(str), TuplesKt.to(Integer.valueOf(i10), Integer.valueOf(i11)));
            }
        }
        return null;
    }

    public final boolean uTIfLNK0(String str) {
        return str != null && new Regex("(0?[1-9]|[12][0-9]|3[01])\\/(0?[1-9]|1[0-2])\\/([0-9]{4})").matches(str);
    }

    public final boolean uYRSwDm(HashMap map) {
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        return (!Intrinsics.areEqual(SDKConstants.TYPE_BANK, map.get("type")) || (charSequence = (CharSequence) map.getOrDefault("identifier", "")) == null || charSequence.length() == 0 || (charSequence2 = (CharSequence) map.getOrDefault(Constants.EVENTS_BANK_NAME, "")) == null || charSequence2.length() == 0 || (charSequence3 = (CharSequence) map.getOrDefault(p524r4.HicDZW.KEY_ACC_REF_ID, "")) == null || charSequence3.length() == 0 || (charSequence4 = (CharSequence) map.getOrDefault("maskedAccNo", "")) == null || charSequence4.length() == 0) ? false : true;
    }

    public final long wZvYQ(AAnYcst timeUnit, int i10, Calendar calendar) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        if (!Intrinsics.areEqual(timeUnit, AAnYcst.MY3jR.eszJ2B0a)) {
            if (Intrinsics.areEqual(timeUnit, AAnYcst.C1794AAnYcst.eszJ2B0a)) {
                return 0L;
            }
            throw new NoWhenBranchMatchedException();
        }
        calendar.add(2, -i10);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(BgOcqi.eszJ2B0a.eszJ2B0a());
        Unit unit = Unit.INSTANCE;
        calendar.set(5, calendar2.get(5));
        return calendar.getTimeInMillis();
    }

    public final Bitmap xAepMXB(View view, int i10, int i11) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        if (bitmapCreateBitmap != null) {
            view.draw(new Canvas(bitmapCreateBitmap));
        }
        return bitmapCreateBitmap;
    }

    public final Uri yRhi0ouT(Context context, Bitmap bitmap) throws IOException {
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), context.getString(net.one97.paytm.passbook.Gyx10a.passbook_title) + BgOcqi.eszJ2B0a.eszJ2B0a() + ".png");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
        fileOutputStream.close();
        return FileProvider.oZ7qYn(context, net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationId() + ".provider", file);
    }

    public final ChatPayeeUser ydGaB1bU(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (!map.containsKey("type")) {
            return null;
        }
        try {
            ChatUserType chatUserTypeSgXstV = sgXstV(map);
            int i10 = chatUserTypeSgXstV == null ? -1 : LNd998w.eszJ2B0a[chatUserTypeSgXstV.ordinal()];
            String str = "";
            if (i10 == 1) {
                String str2 = (String) map.get("identifier");
                if (str2 != null) {
                    str = str2;
                }
                return new CustomerChatPayeeUser(str, (String) map.get("name"), (String) map.get("mobileNo"), (String) map.get("displayName"), (String) map.get("displayPicture"));
            }
            if (i10 == 2) {
                String str3 = (String) map.get("identifier");
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) map.get("name");
                if (str4 != null) {
                    str = str4;
                }
                return new MerchantChatPayeeUser(str3, str, (String) map.get("displayName"), (String) map.get("displayPicture"));
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return null;
                }
                String str5 = (String) map.get("identifier");
                String str6 = str5 == null ? "" : str5;
                String str7 = (String) map.get(Constants.EVENTS_BANK_NAME);
                String str8 = str7 == null ? "" : str7;
                String str9 = (String) map.get(p524r4.HicDZW.KEY_ACC_REF_ID);
                String str10 = str9 == null ? "" : str9;
                String str11 = (String) map.get("maskedAccNo");
                return new BankChatPayeeUser(str6, str8, str10, str11 == null ? "" : str11, (String) map.get("name"), (String) map.get("mobileNo"), (String) map.get("bankLogoUrl"), (String) map.get("ifsc"), (String) map.get("displayName"), (String) map.get("displayPicture"));
            }
            String str12 = (String) map.get("identifier");
            String str13 = str12 == null ? "" : str12;
            String str14 = (String) map.get("vpa");
            if (str14 == null) {
                str14 = "";
            }
            String str15 = (String) map.get(p524r4.HicDZW.KEY_TXN_CATEGORY);
            if (str15 != null) {
                str = str15;
            }
            String str16 = (String) map.get("name");
            String str17 = (String) map.get("mid");
            String str18 = (String) map.get(Constants.EVENTS_BANK_NAME);
            String str19 = (String) map.get("isVerifiedMerchant");
            return new VpaChatPayeeUser(str13, str14, str, str16, str17, str18, str19 != null ? Boolean.valueOf(str19.equals("true")) : null, (String) map.get("displayName"), (String) map.get("displayPicture"));
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0248  */
    /* JADX WARN: Code duplicated, block: B:105:0x0251  */
    /* JADX WARN: Code duplicated, block: B:107:0x0256  */
    /* JADX WARN: Code duplicated, block: B:110:0x025f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0267 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0116  */
    /* JADX WARN: Code duplicated, block: B:50:0x0120  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x014d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0178  */
    /* JADX WARN: Code duplicated, block: B:67:0x0182  */
    /* JADX WARN: Code duplicated, block: B:70:0x019d  */
    /* JADX WARN: Code duplicated, block: B:73:0x01af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x01da  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0215  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x024e -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x025c -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a0 -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ac -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b2 -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00bd -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x010b -> B:46:0x010e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x011c -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0175 -> B:46:0x010e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x017e -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x01d7 -> B:46:0x010e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01e0 -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01ea -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x01f7 -> B:112:0x0264). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0215 -> B:95:0x0221). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x00a2
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object yiLiUsMh(java.util.ArrayList r23, android.content.Context r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instruction units count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.utility.RNKsLmd.yiLiUsMh(java.util.ArrayList, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean yxejkub(HashMap map) {
        CharSequence charSequence;
        return (!Intrinsics.areEqual("CUSTOMER", map.get("type")) || (charSequence = (CharSequence) map.getOrDefault("identifier", "")) == null || charSequence.length() == 0) ? false : true;
    }

    public final void z3luKc() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new N1vNRFSd(null), 3, null);
    }

    public final JsonObject zPJpxWz(PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("transactionDateEpoch", String.valueOf(paymentHistoryTransactionItems.getTxnDate()));
        jsonObject.addProperty(TxnTagBottomSheetV3.STREAM_SOURCE, paymentHistoryTransactionItems.getStreamSource());
        jsonObject.addProperty("txnId", paymentHistoryTransactionItems.getSourceTxnId());
        jsonObject.addProperty(CJRConstants.PAGE_NO, (Number) 2);
        return jsonObject;
    }

    public final Gson zgyCN88q() {
        return (Gson) zDWsfFRp.getValue();
    }

    public final long zlPyDfl(String str) {
        try {
            return cNOKsX().parse(str).getTime();
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return 0L;
        }
    }
}
