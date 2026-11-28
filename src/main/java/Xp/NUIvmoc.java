package Xp;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import Cb.RNKsLmd;
import Cb.YcaGN;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b=\b\u0007\u0018\u0000 X2\u00020\u0001:\u0002YZB\u008f\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010(\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010*\u0012\u0004\b/\u0010(\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b5\u0010(\u001a\u0004\b)\u00102\"\u0004\b3\u00104R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b<\u0010(\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u00107\u0012\u0004\b?\u0010(\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R*\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010A\u0012\u0004\bF\u0010(\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER*\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bG\u0010A\u0012\u0004\bI\u0010(\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER*\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u00107\u0012\u0004\bK\u0010(\u001a\u0004\b@\u00109\"\u0004\bJ\u0010;R*\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010L\u0012\u0004\bP\u0010(\u001a\u0004\b6\u0010M\"\u0004\bN\u0010OR*\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bQ\u00107\u0012\u0004\bS\u0010(\u001a\u0004\b0\u00109\"\u0004\bR\u0010;R*\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bT\u0010A\u0012\u0004\bW\u0010(\u001a\u0004\bU\u0010C\"\u0004\bV\u0010E¨\u0006["}, d2 = {"LXp/NUIvmoc;", "", "", "seen0", "", "id", "", "LXp/JmXmcSi;", "stages", "LXp/SFMiYa;", "campaign", "", "updatedAt", PayUtility.CREATED_AT, "totalSuccessTxnValue", "totalRequiredTxnValue", "status", "", "gmv", "gameExpiry", "currentStage", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/lang/Long;Ljava/util/List;LXp/SFMiYa;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "rjljd6i", "(LXp/NUIvmoc;LBb/LNd998w;LAb/XbU7b;)V", "eszJ2B0a", "Ljava/lang/Long;", "ivfTYNl", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "getId$annotations", "()V", "aXYSYCVY", "Ljava/util/List;", "getStages", "()Ljava/util/List;", "setStages", "(Ljava/util/List;)V", "getStages$annotations", "eLbhX59K", "LXp/SFMiYa;", "()LXp/SFMiYa;", "setCampaign", "(LXp/SFMiYa;)V", "getCampaign$annotations", "zDWsfFRp", "Ljava/lang/String;", "getUpdatedAt", "()Ljava/lang/String;", "setUpdatedAt", "(Ljava/lang/String;)V", "getUpdatedAt$annotations", "getCreatedAt", "setCreatedAt", "getCreatedAt$annotations", "osx7Pl0E", "Ljava/lang/Integer;", "oZ7qYn", "()Ljava/lang/Integer;", "setTotalSuccessTxnValue", "(Ljava/lang/Integer;)V", "getTotalSuccessTxnValue$annotations", "dUI84", "setTotalRequiredTxnValue", "getTotalRequiredTxnValue$annotations", "setStatus", "getStatus$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setGmv", "(Ljava/lang/Boolean;)V", "getGmv$annotations", "zPJpxWz", "setGameExpiry", "getGameExpiry$annotations", "qLLw0g", "getCurrentStage", "setCurrentStage", "getCurrentStage$annotations", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NUIvmoc {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final p739yb.AAnYcst[] q1ORKN = {null, new Cb.N1vNRFSd(JmXmcSi.MY3jR.eszJ2B0a), null, null, null, null, null, null, null, null, null};

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public List stages;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public Integer totalRequiredTxnValue;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public SFMiYa campaign;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public Long id;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public String createdAt;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public String status;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public Integer totalSuccessTxnValue;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public Integer currentStage;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public Boolean gmv;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public String updatedAt;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public String gameExpiry;

    /* JADX INFO: renamed from: Xp.NUIvmoc$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return MY3jR.eszJ2B0a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR implements GMtmhHQ {
        private static final Ab.XbU7b descriptor;
        public static final MY3jR eszJ2B0a;

        static {
            MY3jR mY3jR = new MY3jR();
            eszJ2B0a = mY3jR;
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.vipcashback.kmp.vipmodel.cashback.SupercashGameDetailModel", mY3jR, 11);
            kpPYc30.uYRSwDm("id", true);
            kpPYc30.uYRSwDm("stages", true);
            kpPYc30.uYRSwDm("campaign", true);
            kpPYc30.uYRSwDm("updated_at", true);
            kpPYc30.uYRSwDm("created_at", true);
            kpPYc30.uYRSwDm("total_success_txn_value", true);
            kpPYc30.uYRSwDm("total_required_txn_value", true);
            kpPYc30.uYRSwDm("status", true);
            kpPYc30.uYRSwDm("gmv", true);
            kpPYc30.uYRSwDm("game_expiry", true);
            kpPYc30.uYRSwDm("current_stage", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final NUIvmoc deserialize(Bb.N1vNRFSd decoder) {
            Integer num;
            int i10;
            List list;
            String str;
            Boolean bool;
            String str2;
            Integer num2;
            Integer num3;
            String str3;
            String str4;
            SFMiYa sFMiYa;
            Long l10;
            p739yb.AAnYcst[] aAnYcstArr;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ab.XbU7b xbU7b = descriptor;
            Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b);
            p739yb.AAnYcst[] aAnYcstArr2 = NUIvmoc.q1ORKN;
            Long l11 = null;
            if (rfq3aa8ELbhX59K.rjljd6i()) {
                Long l12 = (Long) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, YcaGN.eszJ2B0a, null);
                List list2 = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b, 1, aAnYcstArr2[1], null);
                SFMiYa sFMiYa2 = (SFMiYa) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, SFMiYa.MY3jR.eszJ2B0a, null);
                HUwff hUwff = HUwff.eszJ2B0a;
                String str5 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, hUwff, null);
                String str6 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, hUwff, null);
                RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
                Integer num4 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, rNKsLmd, null);
                Integer num5 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, rNKsLmd, null);
                String str7 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 7, hUwff, null);
                Boolean bool2 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 8, Cb.GU39Hcg.eszJ2B0a, null);
                String str8 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 9, hUwff, null);
                num = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 10, rNKsLmd, null);
                list = list2;
                l10 = l12;
                bool = bool2;
                str = str8;
                str2 = str7;
                num3 = num5;
                num2 = num4;
                str4 = str5;
                str3 = str6;
                sFMiYa = sFMiYa2;
                i10 = 2047;
            } else {
                int i11 = 1;
                boolean z10 = true;
                int i12 = 0;
                List list3 = null;
                String str9 = null;
                Boolean bool3 = null;
                String str10 = null;
                Integer num6 = null;
                num = null;
                Integer num7 = null;
                String str11 = null;
                String str12 = null;
                SFMiYa sFMiYa3 = null;
                while (z10) {
                    int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b);
                    switch (iC1pvtY) {
                        case -1:
                            z10 = false;
                            aAnYcstArr2 = aAnYcstArr2;
                            i11 = 1;
                            break;
                        case 0:
                            l11 = (Long) rfq3aa8ELbhX59K.fk0tr(xbU7b, 0, YcaGN.eszJ2B0a, l11);
                            i12 |= 1;
                            aAnYcstArr2 = aAnYcstArr2;
                            i11 = 1;
                            break;
                        case 1:
                            aAnYcstArr = aAnYcstArr2;
                            list3 = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b, i11, aAnYcstArr[i11], list3);
                            i12 |= 2;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        case 2:
                            aAnYcstArr = aAnYcstArr2;
                            sFMiYa3 = (SFMiYa) rfq3aa8ELbhX59K.fk0tr(xbU7b, 2, SFMiYa.MY3jR.eszJ2B0a, sFMiYa3);
                            i12 |= 4;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        case 3:
                            aAnYcstArr = aAnYcstArr2;
                            str12 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 3, HUwff.eszJ2B0a, str12);
                            i12 |= 8;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        case 4:
                            aAnYcstArr = aAnYcstArr2;
                            str11 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 4, HUwff.eszJ2B0a, str11);
                            i12 |= 16;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        case 5:
                            aAnYcstArr = aAnYcstArr2;
                            num6 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 5, RNKsLmd.eszJ2B0a, num6);
                            i12 |= 32;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        case 6:
                            aAnYcstArr = aAnYcstArr2;
                            num7 = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 6, RNKsLmd.eszJ2B0a, num7);
                            i12 |= 64;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        case 7:
                            aAnYcstArr = aAnYcstArr2;
                            str10 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 7, HUwff.eszJ2B0a, str10);
                            i12 |= 128;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        case 8:
                            aAnYcstArr = aAnYcstArr2;
                            bool3 = (Boolean) rfq3aa8ELbhX59K.fk0tr(xbU7b, 8, Cb.GU39Hcg.eszJ2B0a, bool3);
                            i12 |= 256;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        case 9:
                            str9 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b, 9, HUwff.eszJ2B0a, str9);
                            i12 |= ConstantsKt.MINIMUM_BLOCK_SIZE;
                            aAnYcstArr2 = aAnYcstArr2;
                            break;
                        case 10:
                            aAnYcstArr = aAnYcstArr2;
                            num = (Integer) rfq3aa8ELbhX59K.fk0tr(xbU7b, 10, RNKsLmd.eszJ2B0a, num);
                            i12 |= RedirectTrail.MAX_SERIALIZED_LEN;
                            aAnYcstArr2 = aAnYcstArr;
                            break;
                        default:
                            throw new p739yb.AXWzg4r(iC1pvtY);
                    }
                }
                i10 = i12;
                list = list3;
                str = str9;
                bool = bool3;
                str2 = str10;
                num2 = num6;
                num3 = num7;
                str3 = str11;
                str4 = str12;
                sFMiYa = sFMiYa3;
                l10 = l11;
            }
            Integer num8 = num;
            rfq3aa8ELbhX59K.aXYSYCVY(xbU7b);
            return new NUIvmoc(i10, l10, list, sFMiYa, str4, str3, num2, num3, str2, bool, str, num8, null);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            p739yb.AAnYcst[] aAnYcstArr = NUIvmoc.q1ORKN;
            p739yb.AAnYcst aAnYcstMTWLV = p768zb.MY3jR.mTWLV(YcaGN.eszJ2B0a);
            p739yb.AAnYcst aAnYcstMTWLV2 = p768zb.MY3jR.mTWLV(aAnYcstArr[1]);
            p739yb.AAnYcst aAnYcstMTWLV3 = p768zb.MY3jR.mTWLV(SFMiYa.MY3jR.eszJ2B0a);
            HUwff hUwff = HUwff.eszJ2B0a;
            p739yb.AAnYcst aAnYcstMTWLV4 = p768zb.MY3jR.mTWLV(hUwff);
            p739yb.AAnYcst aAnYcstMTWLV5 = p768zb.MY3jR.mTWLV(hUwff);
            RNKsLmd rNKsLmd = RNKsLmd.eszJ2B0a;
            return new p739yb.AAnYcst[]{aAnYcstMTWLV, aAnYcstMTWLV2, aAnYcstMTWLV3, aAnYcstMTWLV4, aAnYcstMTWLV5, p768zb.MY3jR.mTWLV(rNKsLmd), p768zb.MY3jR.mTWLV(rNKsLmd), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(Cb.GU39Hcg.eszJ2B0a), p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(rNKsLmd)};
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b encoder, NUIvmoc value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b = descriptor;
            Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
            NUIvmoc.rjljd6i(value, lNd998wELbhX59K, xbU7b);
            lNd998wELbhX59K.aXYSYCVY(xbU7b);
        }

        @Override // p739yb.AAnYcst, p739yb.VI3TfJlk, p739yb.MY3jR
        public final Ab.XbU7b getDescriptor() {
            return descriptor;
        }

        @Override // Cb.GMtmhHQ
        public p739yb.AAnYcst[] typeParametersSerializers() {
            return GMtmhHQ.MY3jR.eszJ2B0a(this);
        }
    }

    public /* synthetic */ NUIvmoc(int i10, Long l10, List list, SFMiYa sFMiYa, String str, String str2, Integer num, Integer num2, String str3, Boolean bool, String str4, Integer num3, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.id = null;
        } else {
            this.id = l10;
        }
        if ((i10 & 2) == 0) {
            this.stages = null;
        } else {
            this.stages = list;
        }
        if ((i10 & 4) == 0) {
            this.campaign = null;
        } else {
            this.campaign = sFMiYa;
        }
        if ((i10 & 8) == 0) {
            this.updatedAt = null;
        } else {
            this.updatedAt = str;
        }
        if ((i10 & 16) == 0) {
            this.createdAt = null;
        } else {
            this.createdAt = str2;
        }
        if ((i10 & 32) == 0) {
            this.totalSuccessTxnValue = null;
        } else {
            this.totalSuccessTxnValue = num;
        }
        if ((i10 & 64) == 0) {
            this.totalRequiredTxnValue = null;
        } else {
            this.totalRequiredTxnValue = num2;
        }
        if ((i10 & 128) == 0) {
            this.status = null;
        } else {
            this.status = str3;
        }
        if ((i10 & 256) == 0) {
            this.gmv = null;
        } else {
            this.gmv = bool;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0) {
            this.gameExpiry = null;
        } else {
            this.gameExpiry = str4;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) == 0) {
            this.currentStage = null;
        } else {
            this.currentStage = num3;
        }
    }

    public static final /* synthetic */ void rjljd6i(NUIvmoc self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = q1ORKN;
        if (output.rtsRj(serialDesc, 0) || self.id != null) {
            output.uTIfLNK0(serialDesc, 0, YcaGN.eszJ2B0a, self.id);
        }
        if (output.rtsRj(serialDesc, 1) || self.stages != null) {
            output.uTIfLNK0(serialDesc, 1, aAnYcstArr[1], self.stages);
        }
        if (output.rtsRj(serialDesc, 2) || self.campaign != null) {
            output.uTIfLNK0(serialDesc, 2, SFMiYa.MY3jR.eszJ2B0a, self.campaign);
        }
        if (output.rtsRj(serialDesc, 3) || self.updatedAt != null) {
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.updatedAt);
        }
        if (output.rtsRj(serialDesc, 4) || self.createdAt != null) {
            output.uTIfLNK0(serialDesc, 4, HUwff.eszJ2B0a, self.createdAt);
        }
        if (output.rtsRj(serialDesc, 5) || self.totalSuccessTxnValue != null) {
            output.uTIfLNK0(serialDesc, 5, RNKsLmd.eszJ2B0a, self.totalSuccessTxnValue);
        }
        if (output.rtsRj(serialDesc, 6) || self.totalRequiredTxnValue != null) {
            output.uTIfLNK0(serialDesc, 6, RNKsLmd.eszJ2B0a, self.totalRequiredTxnValue);
        }
        if (output.rtsRj(serialDesc, 7) || self.status != null) {
            output.uTIfLNK0(serialDesc, 7, HUwff.eszJ2B0a, self.status);
        }
        if (output.rtsRj(serialDesc, 8) || self.gmv != null) {
            output.uTIfLNK0(serialDesc, 8, Cb.GU39Hcg.eszJ2B0a, self.gmv);
        }
        if (output.rtsRj(serialDesc, 9) || self.gameExpiry != null) {
            output.uTIfLNK0(serialDesc, 9, HUwff.eszJ2B0a, self.gameExpiry);
        }
        if (!output.rtsRj(serialDesc, 10) && self.currentStage == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 10, RNKsLmd.eszJ2B0a, self.currentStage);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final SFMiYa getCampaign() {
        return this.campaign;
    }

    /* JADX INFO: renamed from: dUI84, reason: from getter */
    public final Integer getTotalRequiredTxnValue() {
        return this.totalRequiredTxnValue;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final String getGameExpiry() {
        return this.gameExpiry;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: oZ7qYn, reason: from getter */
    public final Integer getTotalSuccessTxnValue() {
        return this.totalSuccessTxnValue;
    }

    /* JADX INFO: renamed from: osx7Pl0E, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Boolean getGmv() {
        return this.gmv;
    }
}
