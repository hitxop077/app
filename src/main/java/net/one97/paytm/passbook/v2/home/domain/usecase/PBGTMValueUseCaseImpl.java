package net.one97.paytm.passbook.v2.home.domain.usecase;

import android.graphics.Color;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.utility.GTMLoader;
import p537ri.Instrument;
import p537ri.Meta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PBGTMValueUseCaseImpl implements W7Cnq5 {
    public final UjGBKKw aXYSYCVY;
    public Map eLbhX59K;
    public final GTMLoader eszJ2B0a;
    public final Lazy ivfTYNl;
    public final Lazy osx7Pl0E;
    public String zDWsfFRp;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.v2.home.domain.usecase.PBGTMValueUseCaseImpl$AAnYcst, reason: from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/passbook/v2/home/domain/usecase/PBGTMValueUseCaseImpl$AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "ifsc", "startColor", "endColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/passbook/v2/home/domain/usecase/PBGTMValueUseCaseImpl$AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIfsc", "getStartColor", "getEndColor", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PbCardColor extends IJRPaytmDataModel {
        public static final int $stable = 0;

        @SerializedName("endColor")
        private final String endColor;

        @SerializedName("ifsc")
        private final String ifsc;

        @SerializedName("startColor")
        private final String startColor;

        public PbCardColor(String ifsc, String startColor, String endColor) {
            Intrinsics.checkNotNullParameter(ifsc, "ifsc");
            Intrinsics.checkNotNullParameter(startColor, "startColor");
            Intrinsics.checkNotNullParameter(endColor, "endColor");
            this.ifsc = ifsc;
            this.startColor = startColor;
            this.endColor = endColor;
        }

        public static /* synthetic */ PbCardColor copy$default(PbCardColor pbCardColor, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = pbCardColor.ifsc;
            }
            if ((i10 & 2) != 0) {
                str2 = pbCardColor.startColor;
            }
            if ((i10 & 4) != 0) {
                str3 = pbCardColor.endColor;
            }
            return pbCardColor.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIfsc() {
            return this.ifsc;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStartColor() {
            return this.startColor;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEndColor() {
            return this.endColor;
        }

        public final PbCardColor copy(String ifsc, String startColor, String endColor) {
            Intrinsics.checkNotNullParameter(ifsc, "ifsc");
            Intrinsics.checkNotNullParameter(startColor, "startColor");
            Intrinsics.checkNotNullParameter(endColor, "endColor");
            return new PbCardColor(ifsc, startColor, endColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PbCardColor)) {
                return false;
            }
            PbCardColor pbCardColor = (PbCardColor) other;
            return Intrinsics.areEqual(this.ifsc, pbCardColor.ifsc) && Intrinsics.areEqual(this.startColor, pbCardColor.startColor) && Intrinsics.areEqual(this.endColor, pbCardColor.endColor);
        }

        public final String getEndColor() {
            return this.endColor;
        }

        public final String getIfsc() {
            return this.ifsc;
        }

        public final String getStartColor() {
            return this.startColor;
        }

        public int hashCode() {
            return (((this.ifsc.hashCode() * 31) + this.startColor.hashCode()) * 31) + this.endColor.hashCode();
        }

        public String toString() {
            return "PbCardColor(ifsc=" + this.ifsc + ", startColor=" + this.startColor + ", endColor=" + this.endColor + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PBGTMValueUseCaseImpl.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PBGTMValueUseCaseImpl.this.zPJpxWz();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public PBGTMValueUseCaseImpl(GTMLoader gtmLoader, UjGBKKw defaultDispatcher) {
        Intrinsics.checkNotNullParameter(gtmLoader, "gtmLoader");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.eszJ2B0a = gtmLoader;
        this.aXYSYCVY = defaultDispatcher;
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.v2.home.domain.usecase.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PBGTMValueUseCaseImpl.q1ORKN();
            }
        });
        this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.v2.home.domain.usecase.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PBGTMValueUseCaseImpl.osx7Pl0E(this.njNibPNp);
            }
        });
        try {
            this.zDWsfFRp = gtmLoader.rtsRj();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(oZ7qYn(), null, null, new MY3jR(null), 3, null);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public static final QLaNltKD osx7Pl0E(PBGTMValueUseCaseImpl pBGTMValueUseCaseImpl) {
        return YcaGN.eszJ2B0a(pBGTMValueUseCaseImpl.aXYSYCVY);
    }

    public static final String q1ORKN() {
        return "[{\"ifsc\":\"HDFC\",\"startColor\":\"#0E55B1\",\"endColor\":\"#06244B\"},{\"ifsc\":\"SBIN\",\"startColor\":\"#1166DD\",\"endColor\":\"#083473\"},{\"ifsc\":\"ICIC\",\"startColor\":\"#C03E3E\",\"endColor\":\"#7B0E0E\"},{\"ifsc\":\"YESB\",\"startColor\":\"#0B4161\",\"endColor\":\"#0366A3\"},{\"ifsc\":\"UBIN\",\"startColor\":\"#286FCD\",\"endColor\":\"#11308E\"},{\"ifsc\":\"CNRB\",\"startColor\":\"#046682\",\"endColor\":\"#03BCF2\"},{\"ifsc\":\"KKBK\",\"startColor\":\"#DF353C\",\"endColor\":\"#84090E\"},{\"ifsc\":\"PUNB\",\"startColor\":\"#6F031E\",\"endColor\":\"#B12449\"},{\"ifsc\":\"UTIB\",\"startColor\":\"#551D34\",\"endColor\":\"#C03E73\"},{\"ifsc\":\"IDIB\",\"startColor\":\"#183883\",\"endColor\":\"#0D2152\"},{\"ifsc\":\"FDRL\",\"startColor\":\"#00488E\",\"endColor\":\"#002F5C\"},{\"ifsc\":\"BKID\",\"startColor\":\"#3273B7\",\"endColor\":\"#123D6A\"},{\"ifsc\":\"IOBA\",\"startColor\":\"#002761\",\"endColor\":\"#0055D2\"},{\"ifsc\":\"BARB\",\"startColor\":\"#E16032\",\"endColor\":\"#862807\"},{\"ifsc\":\"IDFB\",\"startColor\":\"#9B1914\",\"endColor\":\"#500C0A\"},{\"ifsc\":\"INDB\",\"startColor\":\"#B12449\",\"endColor\":\"#6F031E\"},{\"ifsc\":\"AIRP\",\"startColor\":\"#C80000\",\"endColor\":\"#690000\"},{\"ifsc\":\"IBKL\",\"startColor\":\"#F48220\",\"endColor\":\"#83410B\"},{\"ifsc\":\"PYTM\",\"startColor\":\"#00B8F5\",\"endColor\":\"#012A72\"},{\"ifsc\":\"UCBA\",\"startColor\":\"#0044AA\",\"endColor\":\"#479CEA\"},{\"ifsc\":\"CBIN\",\"startColor\":\"#479CEA\",\"endColor\":\"#0D4477\"},{\"ifsc\":\"MAHB\",\"startColor\":\"#009BDC\",\"endColor\":\"#005A7F\"},{\"ifsc\":\"PSIB\",\"startColor\":\"#036E3A\",\"endColor\":\"#004222\"},{\"ifsc\":\"FINO\",\"startColor\":\"#414094\",\"endColor\":\"#2A2957\"},{\"ifsc\":\"HSBC\",\"startColor\":\"#B12449\",\"endColor\":\"#6F031E\"}]";
    }

    @Override // net.one97.paytm.passbook.v2.home.domain.usecase.W7Cnq5
    public String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final List dUI84(String str, String str2) {
        return CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(Color.parseColor(str2))), ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(Color.parseColor(str)))});
    }

    @Override // net.one97.paytm.passbook.v2.home.domain.usecase.W7Cnq5
    public Object eszJ2B0a(Object obj, Continuation continuation) {
        String ifscCode;
        String strTake;
        String strTake2;
        String ifscCode2;
        String str = "";
        if (!(obj instanceof Instrument)) {
            if (!(obj instanceof String)) {
                return CollectionsKt.emptyList();
            }
            Map map = this.eLbhX59K;
            if (map != null) {
                String strTake3 = StringsKt.take((String) obj, 4);
                if (strTake3 == null) {
                    strTake3 = "";
                }
                List list = (List) map.getOrDefault(strTake3, rjljd6i());
                if (list != null) {
                    return list;
                }
            }
            Map mapZPJpxWz = zPJpxWz();
            if (mapZPJpxWz == null) {
                return rjljd6i();
            }
            String strTake4 = StringsKt.take((String) obj, 4);
            return (List) mapZPJpxWz.getOrDefault(strTake4 != null ? strTake4 : "", rjljd6i());
        }
        Map map2 = this.eLbhX59K;
        if (map2 != null) {
            Meta meta = ((Instrument) obj).getMeta();
            if (meta == null || (ifscCode2 = meta.getIfscCode()) == null || (strTake2 = StringsKt.take(ifscCode2, 4)) == null) {
                strTake2 = "";
            }
            List list2 = (List) map2.getOrDefault(strTake2, rjljd6i());
            if (list2 != null) {
                return list2;
            }
        }
        Map mapZPJpxWz2 = zPJpxWz();
        if (mapZPJpxWz2 == null) {
            return rjljd6i();
        }
        Meta meta2 = ((Instrument) obj).getMeta();
        if (meta2 != null && (ifscCode = meta2.getIfscCode()) != null && (strTake = StringsKt.take(ifscCode, 4)) != null) {
            str = strTake;
        }
        return (List) mapZPJpxWz2.getOrDefault(str, rjljd6i());
    }

    public final QLaNltKD oZ7qYn() {
        return (QLaNltKD) this.osx7Pl0E.getValue();
    }

    public final String qLLw0g() {
        return (String) this.ivfTYNl.getValue();
    }

    public final List rjljd6i() {
        return CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4282474978L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4281646837L))});
    }

    public final Map zPJpxWz() {
        try {
            List list = (List) new Gson().fromJson(qLLw0g(), new TypeToken<List<? extends PbCardColor>>() { // from class: net.one97.paytm.passbook.v2.home.domain.usecase.PBGTMValueUseCaseImpl$getUpiBankColor$1$1
            }.getType());
            if (list != null) {
                List list2 = list;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                for (Object obj : list2) {
                    String ifsc = ((PbCardColor) obj).getIfsc();
                    PbCardColor pbCardColor = (PbCardColor) obj;
                    linkedHashMap.put(ifsc, dUI84(pbCardColor.getStartColor(), pbCardColor.getEndColor()));
                }
                this.eLbhX59K = linkedHashMap;
            }
            return this.eLbhX59K;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }
}
