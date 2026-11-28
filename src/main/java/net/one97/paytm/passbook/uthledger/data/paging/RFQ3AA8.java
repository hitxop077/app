package net.one97.paytm.passbook.uthledger.data.paging;

import Hg.PaymentHistoryResponse;
import Jg.UthSearchFilterMetaDataModel;
import Mg.PaymentHistoryTransactionItems;
import android.content.Context;
import androidx.paging.RkdvoZ;
import androidx.paging.ZQB7k;
import androidx.paging.ZTkvew3;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import p477pi.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 extends ZQB7k {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public static final int uYRSwDm = 8;
    public final p325ki.MY3jR aXYSYCVY;
    public final String dUI84;
    public final JQAVH eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public final CJRCommonNetworkCall.VerticalId oZ7qYn;
    public final String osx7Pl0E;
    public HashMap q1ORKN;
    public net.one97.paytm.passbook.uthlisting.ui.view.MY3jR qLLw0g;
    public final String rjljd6i;
    public final PassbookCacheDB zDWsfFRp;
    public net.one97.paytm.passbook.caching.db.uthListing.AAnYcst zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p597th.XbU7b.values().length];
            try {
                iArr[p597th.XbU7b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p597th.XbU7b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.zPJpxWz(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.qLLw0g(this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthledger.data.paging.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1782RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C1782RFQ3AA8(Continuation<? super C1782RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.dUI84(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.aXYSYCVY(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.q1ORKN(null, this);
        }
    }

    public RFQ3AA8(Context context, p325ki.MY3jR paymentHistoryRepository, JQAVH metadataUseCase, PassbookCacheDB passbookCacheDB, String str, String customType, String source, CJRCommonNetworkCall.VerticalId vertical, String requestId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(paymentHistoryRepository, "paymentHistoryRepository");
        Intrinsics.checkNotNullParameter(metadataUseCase, "metadataUseCase");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.eszJ2B0a = context;
        this.aXYSYCVY = paymentHistoryRepository;
        this.eLbhX59K = metadataUseCase;
        this.zDWsfFRp = passbookCacheDB;
        this.ivfTYNl = str;
        this.osx7Pl0E = customType;
        this.dUI84 = source;
        this.oZ7qYn = vertical;
        this.rjljd6i = requestId;
        this.qLLw0g = net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME;
        this.zPJpxWz = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY.eszJ2B0a(passbookCacheDB);
    }

    public static final Unit oZ7qYn(UthSearchFilterMetaDataModel it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ac A[Catch: Exception -> 0x004e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x008a A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x009c A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a4 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0110 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0118 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0134 A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:79:0x014b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x014d A[Catch: Exception -> 0x004e, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0152  */
    /* JADX WARN: Code duplicated, block: B:83:0x0155 A[Catch: Exception -> 0x004e, TRY_LEAVE, TryCatch #0 {Exception -> 0x004e, blocks: (B:20:0x004a, B:34:0x0078, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:47:0x00aa, B:49:0x00b8, B:51:0x00c3, B:53:0x00cb, B:54:0x00cf, B:43:0x009c, B:45:0x00a4, B:56:0x00e2, B:57:0x00e7, B:58:0x00e8, B:60:0x00f2, B:62:0x00f8, B:64:0x00fe, B:66:0x0104, B:68:0x010a, B:74:0x011e, B:76:0x0134, B:77:0x0138, B:70:0x0110, B:72:0x0118, B:80:0x014d, B:83:0x0155, B:102:0x01ac), top: B:110:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0162  */
    /* JADX WARN: Code duplicated, block: B:89:0x0174 A[Catch: Exception -> 0x003b, TryCatch #1 {Exception -> 0x003b, blocks: (B:13:0x0036, B:87:0x0164, B:89:0x0174, B:91:0x0178, B:93:0x0180, B:94:0x0183, B:96:0x018c, B:100:0x0195), top: B:111:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0177  */
    /* JADX WARN: Code duplicated, block: B:93:0x0180 A[Catch: Exception -> 0x003b, TryCatch #1 {Exception -> 0x003b, blocks: (B:13:0x0036, B:87:0x0164, B:89:0x0174, B:91:0x0178, B:93:0x0180, B:94:0x0183, B:96:0x018c, B:100:0x0195), top: B:111:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x018c A[Catch: Exception -> 0x003b, TryCatch #1 {Exception -> 0x003b, blocks: (B:13:0x0036, B:87:0x0164, B:89:0x0174, B:91:0x0178, B:93:0x0180, B:94:0x0183, B:96:0x018c, B:100:0x0195), top: B:111:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0194  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.paging.ZQB7k
    public Object aXYSYCVY(RkdvoZ rkdvoZ, ZTkvew3 zTkvew3, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        RFQ3AA8 rfq3aa8;
        RFQ3AA8 rfq3aa9;
        p597th.AAnYcst aAnYcst;
        int i10;
        PaymentHistoryResponse paymentHistoryResponse;
        String status;
        ArrayList<PaymentHistoryTransactionItems> txns;
        PaymentHistoryResponse paymentHistoryResponse2;
        p597th.MY3jR mY3jRAXYSYCVY;
        PaymentHistoryResponse paymentHistoryResponse3;
        String message;
        NetworkCustomError networkCustomErrorAXYSYCVY;
        p597th.MY3jR mY3jRAXYSYCVY2;
        PaymentHistoryResponse paymentHistoryResponse4;
        String message2;
        p597th.MY3jR mY3jRAXYSYCVY3;
        Integer numBoxInt;
        NetworkCustomError networkCustomErrorAXYSYCVY2;
        JsonElement paginationParams;
        JsonObject jsonObject;
        JsonElement paginationParams2;
        boolean z10;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i11 = w7Cnq5.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i11 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objZPJpxWz = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = w7Cnq5.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            try {
                Objects.toString(rkdvoZ);
                Objects.toString(rkdvoZ);
                if (rkdvoZ != RkdvoZ.PREPEND && !HicDZW.eszJ2B0a.eImdmIyv()) {
                    w7Cnq5.L$0 = this;
                    w7Cnq5.label = 1;
                    objZPJpxWz = zPJpxWz(w7Cnq5);
                    if (objZPJpxWz != coroutine_suspended) {
                        rfq3aa9 = this;
                        aAnYcst = (p597th.AAnYcst) objZPJpxWz;
                        i10 = AAnYcst.eszJ2B0a[aAnYcst.eLbhX59K().ordinal()];
                        if (i10 != 1) {
                            if (i10 == 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            mY3jRAXYSYCVY2 = aAnYcst.aXYSYCVY();
                            if (mY3jRAXYSYCVY2 != null) {
                                paymentHistoryResponse4 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                                if (paymentHistoryResponse4 != null) {
                                    message2 = paymentHistoryResponse4.getMessage();
                                } else {
                                    message2 = null;
                                }
                            } else {
                                paymentHistoryResponse4 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                                if (paymentHistoryResponse4 != null) {
                                    message2 = paymentHistoryResponse4.getMessage();
                                } else {
                                    message2 = null;
                                }
                            }
                            p171fi.AAnYcst aAnYcst2 = p171fi.AAnYcst.eszJ2B0a;
                            String str = rfq3aa9.rjljd6i;
                            String str2 = rfq3aa9.ivfTYNl;
                            String str3 = rfq3aa9.osx7Pl0E;
                            mY3jRAXYSYCVY3 = aAnYcst.aXYSYCVY();
                            if (mY3jRAXYSYCVY3 != null) {
                                numBoxInt = Boxing.boxInt(mY3jRAXYSYCVY3.eLbhX59K());
                            } else {
                                numBoxInt = null;
                            }
                            PaymentHistoryResponse paymentHistoryResponse5 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                            aAnYcst2.eszJ2B0a(str, str2, str3, numBoxInt, paymentHistoryResponse5 != null ? paymentHistoryResponse5.getResponseCode() : null, rfq3aa9.dUI84, rfq3aa9.oZ7qYn);
                            return new ZQB7k.AAnYcst.MY3jR(new Exception(message2));
                        }
                        paymentHistoryResponse = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                        if (paymentHistoryResponse != null) {
                            status = paymentHistoryResponse.getStatus();
                        } else {
                            status = null;
                        }
                        if (StringsKt.equals("Failure", status, true)) {
                            mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
                            if (mY3jRAXYSYCVY != null) {
                                paymentHistoryResponse3 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                                if (paymentHistoryResponse3 != null) {
                                    message = paymentHistoryResponse3.getMessage();
                                } else {
                                    message = null;
                                }
                            } else {
                                paymentHistoryResponse3 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                                if (paymentHistoryResponse3 != null) {
                                    message = paymentHistoryResponse3.getMessage();
                                } else {
                                    message = null;
                                }
                            }
                            p171fi.AAnYcst aAnYcst3 = p171fi.AAnYcst.eszJ2B0a;
                            String str4 = rfq3aa9.rjljd6i;
                            String str5 = rfq3aa9.ivfTYNl;
                            String str6 = rfq3aa9.osx7Pl0E;
                            Integer numBoxInt2 = Boxing.boxInt(200);
                            PaymentHistoryResponse paymentHistoryResponse6 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                            aAnYcst3.eszJ2B0a(str4, str5, str6, numBoxInt2, paymentHistoryResponse6 != null ? paymentHistoryResponse6.getResponseCode() : null, rfq3aa9.dUI84, rfq3aa9.oZ7qYn);
                            return new ZQB7k.AAnYcst.MY3jR(new Exception(message));
                        }
                        if (paymentHistoryResponse != null) {
                            txns = paymentHistoryResponse.getTxns();
                        } else {
                            txns = null;
                        }
                        if (txns != null) {
                            p171fi.AAnYcst.eszJ2B0a.eLbhX59K(rfq3aa9.rjljd6i, rfq3aa9.ivfTYNl, rfq3aa9.osx7Pl0E, Boxing.boxInt(0), false, rfq3aa9.dUI84, rfq3aa9.oZ7qYn);
                            return new ZQB7k.AAnYcst.C0671AAnYcst(false);
                        }
                        w7Cnq5.L$0 = rfq3aa9;
                        w7Cnq5.L$1 = paymentHistoryResponse;
                        w7Cnq5.label = 2;
                        objZPJpxWz = rfq3aa9.q1ORKN(paymentHistoryResponse, w7Cnq5);
                        if (objZPJpxWz != coroutine_suspended) {
                            rfq3aa8 = rfq3aa9;
                            paymentHistoryResponse2 = paymentHistoryResponse;
                            Integer num = (Integer) objZPJpxWz;
                            rfq3aa8.uYRSwDm(paymentHistoryResponse2);
                            HicDZW hicDZW = HicDZW.eszJ2B0a;
                            paginationParams = paymentHistoryResponse2.getPaginationParams();
                            if (paginationParams instanceof JsonObject) {
                                jsonObject = (JsonObject) paginationParams;
                            } else {
                                jsonObject = null;
                            }
                            JsonElement extendedInfo = paymentHistoryResponse2.getExtendedInfo();
                            hicDZW.sgXstV(jsonObject, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null);
                            paginationParams2 = paymentHistoryResponse2.getPaginationParams();
                            if (paginationParams2 == null) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            p171fi.AAnYcst.eszJ2B0a.eLbhX59K(rfq3aa8.rjljd6i, rfq3aa8.ivfTYNl, rfq3aa8.osx7Pl0E, num, z10, rfq3aa8.dUI84, rfq3aa8.oZ7qYn);
                            return new ZQB7k.AAnYcst.C0671AAnYcst(z10);
                        }
                    }
                    return coroutine_suspended;
                }
                Objects.toString(rkdvoZ);
                return new ZQB7k.AAnYcst.C0671AAnYcst(true);
            } catch (Exception e10) {
                e = e10;
                rfq3aa8 = this;
                String str7 = rfq3aa8.rjljd6i;
                e.getMessage();
                Ac.HicDZW.aXYSYCVY(6, "UTHTransactionRemoteMediator", e.getLocalizedMessage());
                p171fi.AAnYcst.eszJ2B0a.dUI84(rfq3aa8.rjljd6i, rfq3aa8.ivfTYNl, rfq3aa8.osx7Pl0E, rfq3aa8.dUI84, rfq3aa8.oZ7qYn);
                return new ZQB7k.AAnYcst.MY3jR(new Exception(rfq3aa8.eszJ2B0a.getString(Gyx10a.passbook_some_went_wrong)));
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paymentHistoryResponse2 = (PaymentHistoryResponse) w7Cnq5.L$1;
            rfq3aa8 = (RFQ3AA8) w7Cnq5.L$0;
            try {
                ResultKt.throwOnFailure(objZPJpxWz);
                Integer num2 = (Integer) objZPJpxWz;
                rfq3aa8.uYRSwDm(paymentHistoryResponse2);
                HicDZW hicDZW2 = HicDZW.eszJ2B0a;
                paginationParams = paymentHistoryResponse2.getPaginationParams();
                if (paginationParams instanceof JsonObject) {
                    jsonObject = (JsonObject) paginationParams;
                } else {
                    jsonObject = null;
                }
                JsonElement extendedInfo2 = paymentHistoryResponse2.getExtendedInfo();
                hicDZW2.sgXstV(jsonObject, extendedInfo2 instanceof JsonObject ? (JsonObject) extendedInfo2 : null);
                paginationParams2 = paymentHistoryResponse2.getPaginationParams();
                if (paginationParams2 == null && paginationParams2.isJsonNull()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                p171fi.AAnYcst.eszJ2B0a.eLbhX59K(rfq3aa8.rjljd6i, rfq3aa8.ivfTYNl, rfq3aa8.osx7Pl0E, num2, z10, rfq3aa8.dUI84, rfq3aa8.oZ7qYn);
                return new ZQB7k.AAnYcst.C0671AAnYcst(z10);
            } catch (Exception e11) {
                e = e11;
                String str8 = rfq3aa8.rjljd6i;
                e.getMessage();
                Ac.HicDZW.aXYSYCVY(6, "UTHTransactionRemoteMediator", e.getLocalizedMessage());
                p171fi.AAnYcst.eszJ2B0a.dUI84(rfq3aa8.rjljd6i, rfq3aa8.ivfTYNl, rfq3aa8.osx7Pl0E, rfq3aa8.dUI84, rfq3aa8.oZ7qYn);
                return new ZQB7k.AAnYcst.MY3jR(new Exception(rfq3aa8.eszJ2B0a.getString(Gyx10a.passbook_some_went_wrong)));
            }
        }
        rfq3aa9 = (RFQ3AA8) w7Cnq5.L$0;
        try {
            ResultKt.throwOnFailure(objZPJpxWz);
            aAnYcst = (p597th.AAnYcst) objZPJpxWz;
            i10 = AAnYcst.eszJ2B0a[aAnYcst.eLbhX59K().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    throw new NoWhenBranchMatchedException();
                }
                mY3jRAXYSYCVY2 = aAnYcst.aXYSYCVY();
                if (mY3jRAXYSYCVY2 != null || (networkCustomErrorAXYSYCVY2 = mY3jRAXYSYCVY2.aXYSYCVY()) == null || (message2 = networkCustomErrorAXYSYCVY2.getAlertMessage()) == null) {
                    paymentHistoryResponse4 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                    if (paymentHistoryResponse4 != null) {
                        message2 = paymentHistoryResponse4.getMessage();
                    } else {
                        message2 = null;
                    }
                }
                p171fi.AAnYcst aAnYcst4 = p171fi.AAnYcst.eszJ2B0a;
                String str9 = rfq3aa9.rjljd6i;
                String str10 = rfq3aa9.ivfTYNl;
                String str11 = rfq3aa9.osx7Pl0E;
                mY3jRAXYSYCVY3 = aAnYcst.aXYSYCVY();
                if (mY3jRAXYSYCVY3 != null) {
                    numBoxInt = Boxing.boxInt(mY3jRAXYSYCVY3.eLbhX59K());
                } else {
                    numBoxInt = null;
                }
                PaymentHistoryResponse paymentHistoryResponse7 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                aAnYcst4.eszJ2B0a(str9, str10, str11, numBoxInt, paymentHistoryResponse7 != null ? paymentHistoryResponse7.getResponseCode() : null, rfq3aa9.dUI84, rfq3aa9.oZ7qYn);
                return new ZQB7k.AAnYcst.MY3jR(new Exception(message2));
            }
            paymentHistoryResponse = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
            if (paymentHistoryResponse != null) {
                status = paymentHistoryResponse.getStatus();
            } else {
                status = null;
            }
            if (StringsKt.equals("Failure", status, true)) {
                mY3jRAXYSYCVY = aAnYcst.aXYSYCVY();
                if (mY3jRAXYSYCVY != null || (networkCustomErrorAXYSYCVY = mY3jRAXYSYCVY.aXYSYCVY()) == null || (message = networkCustomErrorAXYSYCVY.getAlertMessage()) == null) {
                    paymentHistoryResponse3 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                    if (paymentHistoryResponse3 != null) {
                        message = paymentHistoryResponse3.getMessage();
                    } else {
                        message = null;
                    }
                }
                p171fi.AAnYcst aAnYcst5 = p171fi.AAnYcst.eszJ2B0a;
                String str12 = rfq3aa9.rjljd6i;
                String str13 = rfq3aa9.ivfTYNl;
                String str14 = rfq3aa9.osx7Pl0E;
                Integer numBoxInt3 = Boxing.boxInt(200);
                PaymentHistoryResponse paymentHistoryResponse8 = (PaymentHistoryResponse) aAnYcst.eszJ2B0a();
                aAnYcst5.eszJ2B0a(str12, str13, str14, numBoxInt3, paymentHistoryResponse8 != null ? paymentHistoryResponse8.getResponseCode() : null, rfq3aa9.dUI84, rfq3aa9.oZ7qYn);
                return new ZQB7k.AAnYcst.MY3jR(new Exception(message));
            }
            if (paymentHistoryResponse != null) {
                txns = paymentHistoryResponse.getTxns();
            } else {
                txns = null;
            }
            if (txns != null) {
                p171fi.AAnYcst.eszJ2B0a.eLbhX59K(rfq3aa9.rjljd6i, rfq3aa9.ivfTYNl, rfq3aa9.osx7Pl0E, Boxing.boxInt(0), false, rfq3aa9.dUI84, rfq3aa9.oZ7qYn);
                return new ZQB7k.AAnYcst.C0671AAnYcst(false);
            }
            w7Cnq5.L$0 = rfq3aa9;
            w7Cnq5.L$1 = paymentHistoryResponse;
            w7Cnq5.label = 2;
            objZPJpxWz = rfq3aa9.q1ORKN(paymentHistoryResponse, w7Cnq5);
            if (objZPJpxWz != coroutine_suspended) {
                rfq3aa8 = rfq3aa9;
                paymentHistoryResponse2 = paymentHistoryResponse;
                Integer num3 = (Integer) objZPJpxWz;
                rfq3aa8.uYRSwDm(paymentHistoryResponse2);
                HicDZW hicDZW3 = HicDZW.eszJ2B0a;
                paginationParams = paymentHistoryResponse2.getPaginationParams();
                if (paginationParams instanceof JsonObject) {
                    jsonObject = (JsonObject) paginationParams;
                } else {
                    jsonObject = null;
                }
                JsonElement extendedInfo3 = paymentHistoryResponse2.getExtendedInfo();
                hicDZW3.sgXstV(jsonObject, extendedInfo3 instanceof JsonObject ? (JsonObject) extendedInfo3 : null);
                paginationParams2 = paymentHistoryResponse2.getPaginationParams();
                if (paginationParams2 == null) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                p171fi.AAnYcst.eszJ2B0a.eLbhX59K(rfq3aa8.rjljd6i, rfq3aa8.ivfTYNl, rfq3aa8.osx7Pl0E, num3, z10, rfq3aa8.dUI84, rfq3aa8.oZ7qYn);
                return new ZQB7k.AAnYcst.C0671AAnYcst(z10);
            }
            return coroutine_suspended;
        } catch (Exception e12) {
            e = e12;
            rfq3aa8 = rfq3aa9;
            String str15 = rfq3aa8.rjljd6i;
            e.getMessage();
            Ac.HicDZW.aXYSYCVY(6, "UTHTransactionRemoteMediator", e.getLocalizedMessage());
            p171fi.AAnYcst.eszJ2B0a.dUI84(rfq3aa8.rjljd6i, rfq3aa8.ivfTYNl, rfq3aa8.osx7Pl0E, rfq3aa8.dUI84, rfq3aa8.oZ7qYn);
            return new ZQB7k.AAnYcst.MY3jR(new Exception(rfq3aa8.eszJ2B0a.getString(Gyx10a.passbook_some_went_wrong)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object dUI84(String str, String str2, Continuation continuation) {
        C1782RFQ3AA8 c1782rfq3aa8;
        if (continuation instanceof C1782RFQ3AA8) {
            c1782rfq3aa8 = (C1782RFQ3AA8) continuation;
            int i10 = c1782rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1782rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                c1782rfq3aa8 = new C1782RFQ3AA8(continuation);
            }
        } else {
            c1782rfq3aa8 = new C1782RFQ3AA8(continuation);
        }
        C1782RFQ3AA8 c1782rfq3aa9 = c1782rfq3aa8;
        Object objZPJpxWz = c1782rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1782rfq3aa9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            if (str != null) {
                c1782rfq3aa9.label = 1;
                objZPJpxWz = net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a.zPJpxWz(new Function1() { // from class: net.one97.paytm.passbook.uthledger.data.paging.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RFQ3AA8.oZ7qYn((UthSearchFilterMetaDataModel) obj);
                    }
                }, new Function0() { // from class: net.one97.paytm.passbook.uthledger.data.paging.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RFQ3AA8.rjljd6i();
                    }
                }, p467p7.AAnYcst.eszJ2B0a.eszJ2B0a(), this.eLbhX59K, false, false, str, str2, false, false, c1782rfq3aa9);
                if (objZPJpxWz == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objZPJpxWz);
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) objZPJpxWz;
        if (uthSearchFilterMetaDataModel != null) {
            return uthSearchFilterMetaDataModel.getRoutingInfo();
        }
        return null;
    }

    @Override // androidx.paging.ZQB7k
    public Object eszJ2B0a(Continuation continuation) {
        return ZQB7k.MY3jR.SKIP_INITIAL_REFRESH;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q1ORKN(PaymentHistoryResponse paymentHistoryResponse, Continuation continuation) {
        XbU7b xbU7b;
        List list;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objSgXstV = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objSgXstV);
            ArrayList<PaymentHistoryTransactionItems> txns = paymentHistoryResponse.getTxns();
            if (txns != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<PaymentHistoryTransactionItems> it2 = txns.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    PaymentHistoryTransactionItems next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    PaymentHistoryTransactionItems paymentHistoryTransactionItems = next;
                    arrayList.add(Zg.AAnYcst.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems));
                    arrayList2.addAll(Zg.MY3jR.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems));
                }
                net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = this.zPJpxWz;
                if (aAnYcst != null) {
                    xbU7b.label = 1;
                    objSgXstV = aAnYcst.sgXstV(arrayList, arrayList2, xbU7b);
                    if (objSgXstV == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    list = null;
                }
                if (list != null) {
                    return Boxing.boxInt(list.size());
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objSgXstV);
        list = (List) objSgXstV;
        if (list != null) {
            return Boxing.boxInt(list.size());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object qLLw0g(Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        RFQ3AA8 rfq3aa8;
        RFQ3AA8 rfq3aa9;
        HashMap map;
        String strOsx7Pl0E;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objDUI84 = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            if (this.q1ORKN == null) {
                String strQ1ORKN = NUIvmoc.q1ORKN(this.eszJ2B0a);
                String strUTIfLNK0 = NUIvmoc.uTIfLNK0(this.eszJ2B0a);
                n1vNRFSd.L$0 = this;
                n1vNRFSd.L$1 = this;
                n1vNRFSd.label = 1;
                objDUI84 = dUI84(strQ1ORKN, strUTIfLNK0, n1vNRFSd);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rfq3aa8 = this;
                rfq3aa9 = rfq3aa8;
            } else {
                rfq3aa8 = this;
            }
            map = rfq3aa8.q1ORKN;
            if (map != null && (strOsx7Pl0E = p477pi.XbU7b.eszJ2B0a.osx7Pl0E(map, "chatNextListingUrl", rfq3aa8.qLLw0g)) != null) {
                if (strOsx7Pl0E.length() <= 0) {
                    strOsx7Pl0E = null;
                }
                if (strOsx7Pl0E != null) {
                    return strOsx7Pl0E;
                }
            }
            return GTMLoader.eszJ2B0a.aNB31q();
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        rfq3aa9 = (RFQ3AA8) n1vNRFSd.L$1;
        rfq3aa8 = (RFQ3AA8) n1vNRFSd.L$0;
        ResultKt.throwOnFailure(objDUI84);
        rfq3aa9.q1ORKN = (HashMap) objDUI84;
        map = rfq3aa8.q1ORKN;
        if (map != null) {
            if (strOsx7Pl0E.length() <= 0) {
                strOsx7Pl0E = null;
            }
            if (strOsx7Pl0E != null) {
                return strOsx7Pl0E;
            }
        }
        return GTMLoader.eszJ2B0a.aNB31q();
    }

    public final void uTIfLNK0(PaymentHistoryResponse paymentHistoryResponse) {
        HicDZW.eszJ2B0a.mK94T(paymentHistoryResponse);
    }

    public final void uYRSwDm(PaymentHistoryResponse paymentHistoryResponse) {
        String strRJCQt16;
        Long longOrNull;
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        if (hicDZW.zPJpxWz(this.qLLw0g) != null || paymentHistoryResponse == null) {
            return;
        }
        uTIfLNK0(paymentHistoryResponse);
        JsonElement paginationParams = paymentHistoryResponse.getPaginationParams();
        if (paginationParams != null) {
            hicDZW.ydGaB1bU(paginationParams instanceof JsonObject ? (JsonObject) paginationParams : null);
        }
        JsonElement paginationParams2 = paymentHistoryResponse.getPaginationParams();
        JsonObject jsonObject = paginationParams2 instanceof JsonObject ? (JsonObject) paginationParams2 : null;
        if (jsonObject == null || (strRJCQt16 = NUIvmoc.rJCQt16(jsonObject, "fromUpdatedDate")) == null || (longOrNull = StringsKt.toLongOrNull(strRJCQt16)) == null) {
            return;
        }
        hicDZW.aNB31q(longOrNull.longValue());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object zPJpxWz(Continuation continuation) {
        LNd998w lNd998w;
        RFQ3AA8 rfq3aa8;
        JsonObject jsonObject;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        LNd998w lNd998w2 = lNd998w;
        Object objQLLw0g = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objQLLw0g);
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            JsonObject jsonObjectZPJpxWz = hicDZW.zPJpxWz(this.qLLw0g);
            if (jsonObjectZPJpxWz == null) {
                jsonObjectZPJpxWz = new JsonObject();
                jsonObjectZPJpxWz.addProperty(CJRConstants.PAGE_NO, Boxing.boxInt(1));
            }
            JsonObject jsonObject2 = jsonObjectZPJpxWz;
            jsonObject2.addProperty("invalidateVersion", Boxing.boxInt(hicDZW.rJCQt16()));
            p171fi.AAnYcst.eszJ2B0a.aXYSYCVY(this.rjljd6i, this.ivfTYNl, jsonObject2, this.osx7Pl0E, this.dUI84, this.oZ7qYn);
            lNd998w2.L$0 = this;
            lNd998w2.L$1 = jsonObject2;
            lNd998w2.label = 1;
            objQLLw0g = qLLw0g(lNd998w2);
            if (objQLLw0g != coroutine_suspended) {
                rfq3aa8 = this;
                jsonObject = jsonObject2;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQLLw0g);
            return objQLLw0g;
        }
        jsonObject = (JsonObject) lNd998w2.L$1;
        rfq3aa8 = (RFQ3AA8) lNd998w2.L$0;
        ResultKt.throwOnFailure(objQLLw0g);
        String str = (String) objQLLw0g;
        JsonObject jsonObject3 = jsonObject;
        p325ki.MY3jR mY3jR = rfq3aa8.aXYSYCVY;
        String strQ1ORKN = NUIvmoc.q1ORKN(rfq3aa8.eszJ2B0a);
        if (strQ1ORKN == null) {
            strQ1ORKN = "";
        }
        String strUTIfLNK0 = NUIvmoc.uTIfLNK0(rfq3aa8.eszJ2B0a);
        String str2 = strUTIfLNK0 != null ? strUTIfLNK0 : "";
        String str3 = rfq3aa8.dUI84;
        lNd998w2.L$0 = null;
        lNd998w2.L$1 = null;
        lNd998w2.label = 2;
        Object objAXYSYCVY = p325ki.MY3jR.C1496MY3jR.aXYSYCVY(mY3jR, jsonObject3, strQ1ORKN, str, str2, str3, null, lNd998w2, 32, null);
        return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
    }
}
