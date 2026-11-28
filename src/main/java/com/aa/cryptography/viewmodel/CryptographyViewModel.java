package com.aa.cryptography.viewmodel;

import android.util.Pair;
import android.util.Xml;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import com.aa.common.Event;
import com.aa.crypto.dto.SerializedKeyPair;
import com.aa.cryptography.Data;
import com.aa.cryptography.FIDataRange;
import com.aa.cryptography.FiRequestIP;
import com.aa.cryptography.FiRequestOutput;
import com.aa.cryptography.repository.CryptographyRepo;
import com.aa.db.AnumatiTransaction;
import com.aa.db.dao.AnumatiTransactionsDao;
import com.aa.fifetch.xml.Account;
import com.aa.fifetch.xml.Holder;
import com.aa.fifetch.xml.Holders;
import com.aa.fifetch.xml.Profile;
import com.aa.fifetch.xml.Summary;
import com.aa.util.DateUtil;
import com.aa.util.EncryptionUtil;
import com.aa.util.encryption.ClientSideEncryption;
import com.google.gson.Gson;
import com.paytm.sprint.sdk.SprintConfig;
import easypay.manager.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.SFConstants;
import okhttp3.ResponseBody;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p497q7.SFMiYa;
import retrofit2.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 s2\u00020\u0001:\u0001sB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JS\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017Jm\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u008d\u0001\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u00152\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b?\u0010@JO\u0010I\u001a\u00020\u00152\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b2\u0006\u0010C\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\b2\u0006\u0010H\u001a\u000200H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00152\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bM\u0010NJO\u0010R\u001a\u00020\u00152\b\u0010O\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010\b2\u0006\u0010Q\u001a\u00020'2\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bR\u0010SJ\u0015\u0010V\u001a\u0002002\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\b*\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\b¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020\b2\u0006\u0010\\\u001a\u00020\b¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u0004\u0018\u00010\b2\u0006\u0010B\u001a\u00020\b¢\u0006\u0004\b_\u0010^J\u0015\u0010`\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\b¢\u0006\u0004\b`\u0010\u0017J\u0015\u0010a\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\b¢\u0006\u0004\ba\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010cR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020'0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR,\u0010h\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001e0g0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010fR \u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0g0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010fR\u0017\u0010n\u001a\b\u0012\u0004\u0012\u00020'0k8F¢\u0006\u0006\u001a\u0004\bl\u0010mR)\u0010p\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001e0g0k8F¢\u0006\u0006\u001a\u0004\bo\u0010mR\u001d\u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0g0k8F¢\u0006\u0006\u001a\u0004\bq\u0010m\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006t"}, d2 = {"Lcom/aa/cryptography/viewmodel/CryptographyViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lcom/aa/cryptography/repository/CryptographyRepo;", "cryptographyRepo", "Lcom/aa/db/dao/AnumatiTransactionsDao;", "anumatiTransactionDao", "<init>", "(Lcom/aa/cryptography/repository/CryptographyRepo;Lcom/aa/db/dao/AnumatiTransactionsDao;)V", "", "singleConsentId", "", "dataRangeToFetch", CryptographyViewModel._SESSION, CryptographyViewModel._C, "Lkotlinx/coroutines/QChIE25g;", "handler", "transactionId", "Ljava/util/ArrayList;", "Lcom/aa/cryptography/Data;", "callRequestAndFetch", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/QChIE25g;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "postError", "(Ljava/lang/String;)V", "Lretrofit2/ZKBAd;", "Lokhttp3/ResponseBody;", "responseBody", "Ljava/util/HashMap;", SFAsyncDataSourceManager.DESTINATION_HEADER, "consentId", "Landroid/util/Pair;", "Lcom/aa/cryptography/FiRequestIP;", "Lcom/aa/crypto/dto/SerializedKeyPair;", "pair", "callFiFetch", "(Lretrofit2/ZKBAd;Lkotlinx/coroutines/QChIE25g;Ljava/util/HashMap;Ljava/lang/String;Landroid/util/Pair;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countFetchCall", "Lcom/aa/cryptography/FiRequestOutput;", "fiRequestOutput", "", "is200", "Lcom/google/gson/Gson;", "gson", "listData", "fetchCall", "(Lkotlinx/coroutines/QChIE25g;ILcom/aa/cryptography/FiRequestOutput;Ljava/util/HashMap;Ljava/lang/String;ZLcom/google/gson/Gson;Landroid/util/Pair;Ljava/util/ArrayList;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lorg/xmlpull/v1/XmlPullParser;", "parser", "Lcom/aa/fifetch/xml/Account;", "readAcct", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/aa/fifetch/xml/Account;", "Lcom/aa/fifetch/xml/Summary;", "readSummary", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/aa/fifetch/xml/Summary;", "Lcom/aa/fifetch/xml/Profile;", "readProfile", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/aa/fifetch/xml/Profile;", "Lcom/aa/fifetch/xml/Holders;", "readHolders", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/aa/fifetch/xml/Holders;", "Lcom/aa/fifetch/xml/Holder;", "readHolder", "(Lorg/xmlpull/v1/XmlPullParser;)Lcom/aa/fifetch/xml/Holder;", "skip", "(Lorg/xmlpull/v1/XmlPullParser;)V", "decryptedData", "maskedAccNumber", "fipId", "Lcom/aa/cryptography/FIDataRange;", "fIDataRange", "linkRefNumber", "dob", "account", "readXMLAndInsertIntoDB", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aa/cryptography/FIDataRange;Ljava/lang/String;Ljava/lang/String;Lcom/aa/fifetch/xml/Account;)V", "Lcom/aa/db/AnumatiTransaction;", "anumatiTransaction", "insertAnumatiTransaction", "(Lcom/aa/db/AnumatiTransaction;)V", "allConsentIds", "masked_acc_no", "forceFetch", "callFIRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;)V", "Ljava/io/InputStream;", "inputStream", "parse", "(Ljava/io/InputStream;)Lcom/aa/fifetch/xml/Account;", "stringSuspending", "(Lokhttp3/ResponseBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBalanceSum", "()Ljava/lang/String;", "consentIds", "getBalanceSumFiltered", "(Ljava/lang/String;)Ljava/lang/String;", "getConsentId", "deleteAccount", "deleteAccountBasedOnConsent", "Lcom/aa/cryptography/repository/CryptographyRepo;", "Lcom/aa/db/dao/AnumatiTransactionsDao;", "Landroidx/lifecycle/AfGFIA;", "_showLoading", "Landroidx/lifecycle/AfGFIA;", "Lcom/aa/common/Event;", "_fetchError", "", "_balance", "Landroidx/lifecycle/ZKBAd;", "getShowLoading", "()Landroidx/lifecycle/ZKBAd;", "showLoading", "getFetchError", "fetchError", "getBalance", SFConstants.UPI_LITE_BALANCE, "Companion", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CryptographyViewModel extends Q5YIo {
    private static final int MAX_RETRY = 5;
    private static final String _C = "_c";
    private static final String _SESSION = "_session";
    private final AfGFIA _balance;
    private final AfGFIA _fetchError;
    private final AfGFIA _showLoading;
    private final AnumatiTransactionsDao anumatiTransactionDao;
    private final CryptographyRepo cryptographyRepo;

    /* JADX INFO: renamed from: com.aa.cryptography.viewmodel.CryptographyViewModel$callFIRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$callFIRequest$1", f = "CryptographyViewModel.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $_c;
        final /* synthetic */ String $_session;
        final /* synthetic */ String $allConsentIds;
        final /* synthetic */ int $dataRangeToFetch;
        final /* synthetic */ boolean $forceFetch;
        final /* synthetic */ QChIE25g $handler;
        final /* synthetic */ String $transactionId;
        int label;

        /* JADX INFO: renamed from: com.aa.cryptography.viewmodel.CryptographyViewModel$callFIRequest$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$callFIRequest$1$1", f = "CryptographyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C08221 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $_c;
            final /* synthetic */ String $_session;
            final /* synthetic */ String $allConsentIds;
            final /* synthetic */ int $dataRangeToFetch;
            final /* synthetic */ boolean $forceFetch;
            final /* synthetic */ QChIE25g $handler;
            final /* synthetic */ String $transactionId;
            int label;
            final /* synthetic */ CryptographyViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08221(CryptographyViewModel cryptographyViewModel, String str, boolean z10, String str2, int i10, String str3, String str4, QChIE25g qChIE25g, Continuation<? super C08221> continuation) {
                super(2, continuation);
                this.this$0 = cryptographyViewModel;
                this.$allConsentIds = str;
                this.$forceFetch = z10;
                this.$transactionId = str2;
                this.$dataRangeToFetch = i10;
                this.$_session = str3;
                this.$_c = str4;
                this.$handler = qChIE25g;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C08221(this.this$0, this.$allConsentIds, this.$forceFetch, this.$transactionId, this.$dataRangeToFetch, this.$_session, this.$_c, this.$handler, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0._showLoading.postValue(Boxing.boxBoolean(false));
                String str = this.$allConsentIds;
                List listSplit$default = str != null ? StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null) : null;
                if (listSplit$default != null) {
                    CryptographyViewModel cryptographyViewModel = this.this$0;
                    Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(cryptographyViewModel), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CryptographyViewModel$callFIRequest$1$1$1$1(listSplit$default, this.$forceFetch, cryptographyViewModel, this.$transactionId, this.$dataRangeToFetch, this.$_session, this.$_c, this.$handler, null), 2, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C08221) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z10, String str2, int i10, String str3, String str4, QChIE25g qChIE25g, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$allConsentIds = str;
            this.$forceFetch = z10;
            this.$transactionId = str2;
            this.$dataRangeToFetch = i10;
            this.$_session = str3;
            this.$_c = str4;
            this.$handler = qChIE25g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CryptographyViewModel.this.new AnonymousClass1(this.$allConsentIds, this.$forceFetch, this.$transactionId, this.$dataRangeToFetch, this.$_session, this.$_c, this.$handler, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                C08221 c08221 = new C08221(CryptographyViewModel.this, this.$allConsentIds, this.$forceFetch, this.$transactionId, this.$dataRangeToFetch, this.$_session, this.$_c, this.$handler, null);
                this.label = 1;
                if (HicDZW.dUI84(ujGBKKwAXYSYCVY, c08221, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.aa.cryptography.viewmodel.CryptographyViewModel$callFiFetch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel", f = "CryptographyViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {SFMiYa.INTENT_PASSWORD_RESET, 206}, m = "callFiFetch", n = {"this", "handler", SFAsyncDataSourceManager.DESTINATION_HEADER, "consentId", "pair", "transactionId", "gson"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    public static final class C24151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C24151(Continuation<? super C24151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CryptographyViewModel.this.callFiFetch(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.aa.cryptography.viewmodel.CryptographyViewModel$callRequestAndFetch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel", f = "CryptographyViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {Constants.ACTION_START_NB_OTP, Constants.ACTION_NB_WV_LOGIN_CLICKED}, m = "callRequestAndFetch", n = {"this", "singleConsentId", "handler", "transactionId", "listData", "pair", SFAsyncDataSourceManager.DESTINATION_HEADER, "this", "transactionId", "listData"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2"})
    public static final class C24161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C24161(Continuation<? super C24161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CryptographyViewModel.this.callRequestAndFetch(null, 0, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.aa.cryptography.viewmodel.CryptographyViewModel$insertAnumatiTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$insertAnumatiTransaction$1", f = "CryptographyViewModel.kt", i = {}, l = {465}, m = "invokeSuspend", n = {}, s = {})
    public static final class C24171 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnumatiTransaction $anumatiTransaction;
        int label;

        /* JADX INFO: renamed from: com.aa.cryptography.viewmodel.CryptographyViewModel$insertAnumatiTransaction$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel$insertAnumatiTransaction$1$1", f = "CryptographyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C08231 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ AnumatiTransaction $anumatiTransaction;
            int label;
            final /* synthetic */ CryptographyViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C08231(CryptographyViewModel cryptographyViewModel, AnumatiTransaction anumatiTransaction, Continuation<? super C08231> continuation) {
                super(2, continuation);
                this.this$0 = cryptographyViewModel;
                this.$anumatiTransaction = anumatiTransaction;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C08231(this.this$0, this.$anumatiTransaction, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.anumatiTransactionDao.addTransaction(this.$anumatiTransaction);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C08231) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C24171(AnumatiTransaction anumatiTransaction, Continuation<? super C24171> continuation) {
            super(2, continuation);
            this.$anumatiTransaction = anumatiTransaction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CryptographyViewModel.this.new C24171(this.$anumatiTransaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                C08231 c08231 = new C08231(CryptographyViewModel.this, this.$anumatiTransaction, null);
                this.label = 1;
                if (HicDZW.dUI84(ujGBKKwAXYSYCVY, c08231, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C24171) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.aa.cryptography.viewmodel.CryptographyViewModel$stringSuspending$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.aa.cryptography.viewmodel.CryptographyViewModel", f = "CryptographyViewModel.kt", i = {}, l = {474}, m = "stringSuspending", n = {}, s = {})
    public static final class C24181 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C24181(Continuation<? super C24181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CryptographyViewModel.this.stringSuspending(null, this);
        }
    }

    public CryptographyViewModel(CryptographyRepo cryptographyRepo, AnumatiTransactionsDao anumatiTransactionDao) {
        Intrinsics.checkNotNullParameter(cryptographyRepo, "cryptographyRepo");
        Intrinsics.checkNotNullParameter(anumatiTransactionDao, "anumatiTransactionDao");
        this.cryptographyRepo = cryptographyRepo;
        this.anumatiTransactionDao = anumatiTransactionDao;
        this._showLoading = new AfGFIA();
        this._fetchError = new AfGFIA();
        this._balance = new AfGFIA();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object callFiFetch(ZKBAd<ResponseBody> zKBAd, QChIE25g qChIE25g, HashMap<String, String> map, String str, Pair<FiRequestIP, SerializedKeyPair> pair, String str2, Continuation<? super ArrayList<Data>> continuation) {
        C24151 c24151;
        Gson gson;
        String str3;
        QChIE25g qChIE25g2;
        String str4;
        HashMap<String, String> map2;
        Pair<FiRequestIP, SerializedKeyPair> pair2;
        CryptographyViewModel cryptographyViewModel;
        Gson gson2;
        String str5;
        Object objFetchCall;
        if (continuation instanceof C24151) {
            c24151 = (C24151) continuation;
            int i10 = c24151.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24151.label = i10 - Integer.MIN_VALUE;
            } else {
                c24151 = new C24151(continuation);
            }
        } else {
            c24151 = new C24151(continuation);
        }
        C24151 c24152 = c24151;
        Object objStringSuspending = c24152.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24152.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objStringSuspending);
            gson = new Gson();
            ResponseBody responseBody = (ResponseBody) zKBAd.eszJ2B0a();
            if (responseBody != null) {
                c24152.L$0 = this;
                c24152.L$1 = qChIE25g;
                c24152.L$2 = map;
                str3 = str;
                c24152.L$3 = str3;
                c24152.L$4 = pair;
                c24152.L$5 = str2;
                c24152.L$6 = gson;
                c24152.L$7 = gson;
                c24152.label = 1;
                objStringSuspending = stringSuspending(responseBody, c24152);
                if (objStringSuspending != coroutine_suspended) {
                    qChIE25g2 = qChIE25g;
                    str4 = str2;
                    map2 = map;
                    pair2 = pair;
                    cryptographyViewModel = this;
                    gson2 = gson;
                }
            } else {
                str3 = str;
                qChIE25g2 = qChIE25g;
                str4 = str2;
                map2 = map;
                pair2 = pair;
                cryptographyViewModel = this;
                gson2 = gson;
                str5 = "";
                QChIE25g qChIE25g3 = qChIE25g2;
                Gson gson3 = gson2;
                String str6 = str4;
                CryptographyViewModel cryptographyViewModel2 = cryptographyViewModel;
                Pair<FiRequestIP, SerializedKeyPair> pair3 = pair2;
                HashMap<String, String> map3 = map2;
                Object objFromJson = gson.fromJson(str5, (Class<Object>) FiRequestOutput.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(\n         …put::class.java\n        )");
                ArrayList<Data> arrayList = new ArrayList<>();
                c24152.L$0 = null;
                c24152.L$1 = null;
                c24152.L$2 = null;
                c24152.L$3 = null;
                c24152.L$4 = null;
                c24152.L$5 = null;
                c24152.L$6 = null;
                c24152.L$7 = null;
                c24152.label = 2;
                objFetchCall = cryptographyViewModel2.fetchCall(qChIE25g3, 0, (FiRequestOutput) objFromJson, map3, str3, false, gson3, pair3, arrayList, str6, c24152);
                if (objFetchCall != coroutine_suspended) {
                    return objFetchCall;
                }
            }
            return coroutine_suspended;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objStringSuspending);
            return objStringSuspending;
        }
        gson = (Gson) c24152.L$7;
        gson2 = (Gson) c24152.L$6;
        str4 = (String) c24152.L$5;
        pair2 = (Pair) c24152.L$4;
        str3 = (String) c24152.L$3;
        map2 = (HashMap) c24152.L$2;
        qChIE25g2 = (QChIE25g) c24152.L$1;
        cryptographyViewModel = (CryptographyViewModel) c24152.L$0;
        ResultKt.throwOnFailure(objStringSuspending);
        str5 = (String) objStringSuspending;
        if (str5 == null) {
            str5 = "";
        }
        QChIE25g qChIE25g4 = qChIE25g2;
        Gson gson4 = gson2;
        String str7 = str4;
        CryptographyViewModel cryptographyViewModel3 = cryptographyViewModel;
        Pair<FiRequestIP, SerializedKeyPair> pair4 = pair2;
        HashMap<String, String> map4 = map2;
        Object objFromJson2 = gson.fromJson(str5, (Class<Object>) FiRequestOutput.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson2, "gson.fromJson(\n         …put::class.java\n        )");
        ArrayList<Data> arrayList2 = new ArrayList<>();
        c24152.L$0 = null;
        c24152.L$1 = null;
        c24152.L$2 = null;
        c24152.L$3 = null;
        c24152.L$4 = null;
        c24152.L$5 = null;
        c24152.L$6 = null;
        c24152.L$7 = null;
        c24152.label = 2;
        objFetchCall = cryptographyViewModel3.fetchCall(qChIE25g4, 0, (FiRequestOutput) objFromJson2, map4, str3, false, gson4, pair4, arrayList2, str7, c24152);
        if (objFetchCall != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objFetchCall;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.ArrayList] */
    public final Object callRequestAndFetch(String str, int i10, String str2, String str3, QChIE25g qChIE25g, String str4, Continuation<? super ArrayList<Data>> continuation) {
        C24161 c24161;
        Ref.ObjectRef objectRef;
        HashMap<String, String> map;
        String str5;
        Ref.ObjectRef objectRef2;
        Pair<FiRequestIP, SerializedKeyPair> pair;
        Object obj;
        QChIE25g qChIE25g2;
        String str6;
        CryptographyViewModel cryptographyViewModel;
        Ref.ObjectRef objectRef3;
        CryptographyViewModel cryptographyViewModel2;
        String str7;
        T t10;
        if (continuation instanceof C24161) {
            c24161 = (C24161) continuation;
            int i11 = c24161.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24161.label = i11 - Integer.MIN_VALUE;
            } else {
                c24161 = new C24161(continuation);
            }
        } else {
            c24161 = new C24161(continuation);
        }
        C24161 c24162 = c24161;
        Object obj2 = c24162.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = c24162.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj2);
            objectRef = new Ref.ObjectRef();
            objectRef.element = new ArrayList();
            Pair<FiRequestIP, SerializedKeyPair> payload = EncryptionUtil.getPayload(UUID.randomUUID().toString(), str, i10);
            if (payload != null) {
                map = new HashMap<>();
                map.put(_SESSION, str2);
                map.put(_C, str3);
                CryptographyRepo cryptographyRepo = this.cryptographyRepo;
                Object obj3 = payload.first;
                Intrinsics.checkNotNullExpressionValue(obj3, "pair.first");
                c24162.L$0 = this;
                c24162.L$1 = str;
                c24162.L$2 = qChIE25g;
                c24162.L$3 = str4;
                c24162.L$4 = objectRef;
                c24162.L$5 = payload;
                c24162.L$6 = map;
                c24162.label = 1;
                Object objFiRequest = cryptographyRepo.fiRequest((FiRequestIP) obj3, map, c24162);
                if (objFiRequest != coroutine_suspended) {
                    str5 = str;
                    objectRef2 = objectRef;
                    pair = payload;
                    obj = objFiRequest;
                    qChIE25g2 = qChIE25g;
                    str6 = str4;
                    cryptographyViewModel = this;
                }
                return coroutine_suspended;
            }
            return objectRef.element;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef2 = (Ref.ObjectRef) c24162.L$3;
            objectRef3 = (Ref.ObjectRef) c24162.L$2;
            str7 = (String) c24162.L$1;
            cryptographyViewModel2 = (CryptographyViewModel) c24162.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                t10 = obj2;
                objectRef2.element = t10;
            } catch (Exception unused) {
                cryptographyViewModel2.postError(str7);
            }
            objectRef = objectRef3;
            return objectRef.element;
        }
        HashMap<String, String> map2 = (HashMap) c24162.L$6;
        Pair<FiRequestIP, SerializedKeyPair> pair2 = (Pair) c24162.L$5;
        Ref.ObjectRef objectRef4 = (Ref.ObjectRef) c24162.L$4;
        String str8 = (String) c24162.L$3;
        QChIE25g qChIE25g3 = (QChIE25g) c24162.L$2;
        String str9 = (String) c24162.L$1;
        CryptographyViewModel cryptographyViewModel3 = (CryptographyViewModel) c24162.L$0;
        ResultKt.throwOnFailure(obj2);
        map = map2;
        objectRef2 = objectRef4;
        qChIE25g2 = qChIE25g3;
        str5 = str9;
        pair = pair2;
        cryptographyViewModel = cryptographyViewModel3;
        str6 = str8;
        obj = obj2;
        ZKBAd<ResponseBody> zKBAd = (ZKBAd) obj;
        if (zKBAd.aXYSYCVY() == 200) {
            try {
                c24162.L$0 = cryptographyViewModel;
                c24162.L$1 = str6;
                c24162.L$2 = objectRef2;
                c24162.L$3 = objectRef2;
                c24162.L$4 = null;
                c24162.L$5 = null;
                c24162.L$6 = null;
                c24162.label = 2;
                Object objCallFiFetch = cryptographyViewModel.callFiFetch(zKBAd, qChIE25g2, map, str5, pair, str6, c24162);
                if (objCallFiFetch != coroutine_suspended) {
                    objectRef3 = objectRef2;
                    cryptographyViewModel2 = cryptographyViewModel;
                    str7 = str6;
                    t10 = objCallFiFetch;
                    objectRef2.element = t10;
                    objectRef = objectRef3;
                }
                return coroutine_suspended;
            } catch (Exception unused2) {
                objectRef3 = objectRef2;
                cryptographyViewModel2 = cryptographyViewModel;
                str7 = str6;
                cryptographyViewModel2.postError(str7);
            }
        } else {
            objectRef2.element = null;
            cryptographyViewModel.postError(str6);
            objectRef = objectRef2;
        }
        return objectRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchCall(QChIE25g qChIE25g, int i10, FiRequestOutput fiRequestOutput, HashMap<String, String> map, String str, boolean z10, Gson gson, Pair<FiRequestIP, SerializedKeyPair> pair, ArrayList<Data> arrayList, String str2, Continuation<? super ArrayList<Data>> continuation) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i10;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = z10;
        return Lx1jI.aXYSYCVY(CuakH3s9.eszJ2B0a(this), qChIE25g, null, new CryptographyViewModel$fetchCall$fetchCallResponse$1(intRef, this, fiRequestOutput, map, booleanRef, SprintConfig.DEFAULT_CACHE_TIMEOUT, qChIE25g, str, z10, gson, pair, arrayList, str2, null), 2, null).rjljd6i(continuation);
    }

    private final void insertAnumatiTransaction(AnumatiTransaction anumatiTransaction) {
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new C24171(anumatiTransaction, null), 3, null);
    }

    private final void postError(String transactionId) {
        this._fetchError.postValue(new Event(new Pair(transactionId, "{\"state\": \"FETCH_ERROR\"}")));
    }

    private final Account readAcct(XmlPullParser parser) throws XmlPullParserException, IOException {
        Account account = new Account();
        parser.require(2, null, SFMiYa.WISH_LIST_SOURCE_ACCOUNT);
        while (parser.next() != 3) {
            if (parser.getEventType() == 2) {
                String name = parser.getName();
                if (Intrinsics.areEqual(name, "Profile")) {
                    account.setProfile(readProfile(parser));
                } else if (Intrinsics.areEqual(name, "Summary")) {
                    account.setSummary(readSummary(parser));
                } else {
                    skip(parser);
                }
            }
        }
        return account;
    }

    private final Holder readHolder(XmlPullParser parser) throws XmlPullParserException, IOException {
        parser.require(2, null, "Holder");
        Holder holder = new Holder();
        parser.getName();
        holder.setDob(parser.getAttributeValue(null, "dob"));
        parser.nextTag();
        return holder;
    }

    private final Holders readHolders(XmlPullParser parser) throws XmlPullParserException, IOException {
        parser.require(2, null, "Holders");
        Holders holders = new Holders();
        while (parser.next() != 3) {
            if (parser.getEventType() == 2) {
                if (Intrinsics.areEqual(parser.getName(), "Holder")) {
                    holders.setHolders(readHolder(parser));
                } else {
                    skip(parser);
                }
            }
        }
        return holders;
    }

    private final Profile readProfile(XmlPullParser parser) throws XmlPullParserException, IOException {
        parser.require(2, null, "Profile");
        Profile profile = new Profile();
        while (parser.next() != 3) {
            if (parser.getEventType() == 2) {
                if (Intrinsics.areEqual(parser.getName(), "Holders")) {
                    profile.setHolders(readHolders(parser));
                } else {
                    skip(parser);
                }
            }
        }
        return profile;
    }

    private final Summary readSummary(XmlPullParser parser) throws XmlPullParserException, IOException {
        parser.require(2, null, "Summary");
        Summary summary = new Summary();
        String attributeValue = parser.getAttributeValue(null, "currentBalance");
        Intrinsics.checkNotNullExpressionValue(attributeValue, "parser.getAttributeValue(null,\"currentBalance\")");
        summary.setCurrentBalance(attributeValue);
        String attributeValue2 = parser.getAttributeValue(null, "type");
        Intrinsics.checkNotNullExpressionValue(attributeValue2, "parser.getAttributeValue(null,\"type\")");
        summary.setType(attributeValue2);
        return summary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readXMLAndInsertIntoDB(String decryptedData, String maskedAccNumber, String fipId, String consentId, FIDataRange fIDataRange, String linkRefNumber, String dob, Account account) {
        Summary summary = account.getSummary();
        String type = account.getSummary().getType();
        double d10 = Double.parseDouble(summary.getCurrentBalance());
        String iSO8601Date = EncryptionUtil.getISO8601Date(DateUtil.now());
        Intrinsics.checkNotNullExpressionValue(iSO8601Date, "getISO8601Date(DateUtil.now())");
        String iSO8601Date2 = EncryptionUtil.getISO8601Date(DateUtil.now());
        Intrinsics.checkNotNullExpressionValue(iSO8601Date2, "getISO8601Date(DateUtil.now())");
        insertAnumatiTransaction(new AnumatiTransaction(consentId, maskedAccNumber, fipId, ClientSideEncryption.INSTANCE.getEncryptedPayload(decryptedData), d10, iSO8601Date, iSO8601Date2, dob, type, fIDataRange.getFrom(), fIDataRange.getTo(), linkRefNumber));
    }

    private final void skip(XmlPullParser parser) throws XmlPullParserException, IOException {
        parser.getName();
        if (parser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i10 = 1;
        while (i10 != 0) {
            int next = parser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    public final void callFIRequest(String allConsentIds, String _session, String _c, int dataRangeToFetch, String masked_acc_no, boolean forceFetch, String transactionId) {
        CryptographyViewModel$callFIRequest$$inlined$CoroutineExceptionHandler$1 cryptographyViewModel$callFIRequest$$inlined$CoroutineExceptionHandler$1 = new CryptographyViewModel$callFIRequest$$inlined$CoroutineExceptionHandler$1(QChIE25g.mK94T, this);
        Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), cryptographyViewModel$callFIRequest$$inlined$CoroutineExceptionHandler$1, null, new AnonymousClass1(allConsentIds, forceFetch, transactionId, dataRangeToFetch, _session, _c, cryptographyViewModel$callFIRequest$$inlined$CoroutineExceptionHandler$1, null), 2, null);
    }

    public final void deleteAccount(String maskedAccNumber) {
        Intrinsics.checkNotNullParameter(maskedAccNumber, "maskedAccNumber");
        this.anumatiTransactionDao.deleteAccount(maskedAccNumber);
    }

    public final void deleteAccountBasedOnConsent(String consentId) {
        Intrinsics.checkNotNullParameter(consentId, "consentId");
        this.anumatiTransactionDao.deleteAllBasedOnConsentId(consentId);
    }

    public final androidx.lifecycle.ZKBAd getBalance() {
        return this._balance;
    }

    public final String getBalanceSum() {
        Integer numIsBalanceExist = this.anumatiTransactionDao.isBalanceExist();
        return (numIsBalanceExist != null && numIsBalanceExist.intValue() == 1) ? String.valueOf(this.anumatiTransactionDao.getBalanceSum()) : "NAN";
    }

    public final String getBalanceSumFiltered(String consentIds) {
        Intrinsics.checkNotNullParameter(consentIds, "consentIds");
        Integer numIsBalanceExist = this.anumatiTransactionDao.isBalanceExist(consentIds);
        return (numIsBalanceExist != null && numIsBalanceExist.intValue() == 1) ? String.valueOf(this.anumatiTransactionDao.getBalanceSumFiltered(consentIds)) : "NAN";
    }

    public final String getConsentId(String maskedAccNumber) {
        Intrinsics.checkNotNullParameter(maskedAccNumber, "maskedAccNumber");
        return this.anumatiTransactionDao.getConsentId(maskedAccNumber);
    }

    public final androidx.lifecycle.ZKBAd getFetchError() {
        return this._fetchError;
    }

    public final androidx.lifecycle.ZKBAd getShowLoading() {
        return this._showLoading;
    }

    public final Account parse(InputStream inputStream) throws XmlPullParserException, IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            Intrinsics.checkNotNullExpressionValue(xmlPullParserNewPullParser, "newPullParser()");
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(inputStream, null);
            xmlPullParserNewPullParser.nextTag();
            Account acct = readAcct(xmlPullParserNewPullParser);
            CloseableKt.closeFinally(inputStream, null);
            return acct;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(inputStream, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object stringSuspending(ResponseBody responseBody, Continuation<? super String> continuation) {
        C24181 c24181;
        if (continuation instanceof C24181) {
            c24181 = (C24181) continuation;
            int i10 = c24181.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24181.label = i10 - Integer.MIN_VALUE;
            } else {
                c24181 = new C24181(continuation);
            }
        } else {
            c24181 = new C24181(continuation);
        }
        Object objDUI84 = c24181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24181.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
            CryptographyViewModel$stringSuspending$response$1 cryptographyViewModel$stringSuspending$response$1 = new CryptographyViewModel$stringSuspending$response$1(responseBody, null);
            c24181.label = 1;
            objDUI84 = HicDZW.dUI84(ujGBKKwAXYSYCVY, cryptographyViewModel$stringSuspending$response$1, c24181);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return (String) objDUI84;
    }
}
