package Xp;

import Cb.FjjWA4N;
import Cb.GMtmhHQ;
import Cb.HUwff;
import Cb.KpPYc30;
import Cb.RNKsLmd;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b1\b\u0007\u0018\u0000 I2\u00020\u0001:\u0002JKBu\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010\u001f\u0012\u0004\b)\u0010%\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R(\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010%\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u0010\u001f\u0012\u0004\b4\u0010%\u001a\u0004\b2\u0010!\"\u0004\b3\u0010#R*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u00105\u0012\u0004\b9\u0010%\u001a\u0004\b1\u00106\"\u0004\b7\u00108R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010:\u0012\u0004\b?\u0010%\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R0\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010A\u0012\u0004\bE\u0010%\u001a\u0004\b*\u0010B\"\u0004\bC\u0010DR0\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bF\u0010A\u0012\u0004\bH\u0010%\u001a\u0004\b&\u0010B\"\u0004\bG\u0010D¨\u0006L"}, d2 = {"LXp/RFQ3AA8;", "", "", "seen0", "", "tags", "title", "id", WXOAuthModule.OPEN_URL_PARAM_KEY_SEO_URL, "LXp/Bv3FS;", SFConstants.KEY_VIEW_LAYOUT, "LXp/XbU7b;", SFConstants.KEY_ITEM_LAYOUT, "", "LXp/JQAVH;", "superCashGameV4List", "LXp/MY3jR;", "campaignDataList", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;LXp/Bv3FS;LXp/XbU7b;Ljava/util/List;Ljava/util/List;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "osx7Pl0E", "(LXp/RFQ3AA8;LBb/LNd998w;LAb/XbU7b;)V", "eszJ2B0a", "Ljava/lang/String;", "ivfTYNl", "()Ljava/lang/String;", "setTags", "(Ljava/lang/String;)V", "getTags$annotations", "()V", "aXYSYCVY", "getTitle", "setTitle", "getTitle$annotations", "eLbhX59K", "I", "getId", "()I", "setId", "(I)V", "getId$annotations", "zDWsfFRp", "getSeoUrl", "setSeoUrl", "getSeoUrl$annotations", "LXp/Bv3FS;", "()LXp/Bv3FS;", "setTagViewLayoutModel", "(LXp/Bv3FS;)V", "getTagViewLayoutModel$annotations", "LXp/XbU7b;", "getTagItemLayoutModel", "()LXp/XbU7b;", "setTagItemLayoutModel", "(LXp/XbU7b;)V", "getTagItemLayoutModel$annotations", "dUI84", "Ljava/util/List;", "()Ljava/util/List;", "setSuperCashGameV4List", "(Ljava/util/List;)V", "getSuperCashGameV4List$annotations", "oZ7qYn", "setCampaignDataList", "getCampaignDataList$annotations", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final p739yb.AAnYcst[] rjljd6i = {null, null, null, null, null, null, new Cb.N1vNRFSd(JQAVH.MY3jR.eszJ2B0a), new Cb.N1vNRFSd(Xp.MY3jR.C0238MY3jR.eszJ2B0a)};

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public List superCashGameV4List;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public int id;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public String tags;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public Bv3FS tagViewLayoutModel;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public List campaignDataList;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public XbU7b tagItemLayoutModel;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public String seoUrl;

    /* JADX INFO: renamed from: Xp.RFQ3AA8$AAnYcst, reason: from kotlin metadata */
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
            KpPYc30 kpPYc30 = new KpPYc30("net.one97.paytm.vipcashback.kmp.vipmodel.cashback.BulkTagData", mY3jR, 8);
            kpPYc30.uYRSwDm("tags", true);
            kpPYc30.uYRSwDm("title", true);
            kpPYc30.uYRSwDm("id", true);
            kpPYc30.uYRSwDm("seourl", true);
            kpPYc30.uYRSwDm(SFConstants.KEY_VIEW_LAYOUT, true);
            kpPYc30.uYRSwDm(SFConstants.KEY_ITEM_LAYOUT, true);
            kpPYc30.uYRSwDm("superCashGameV4List", true);
            kpPYc30.uYRSwDm("campaignDataList", true);
            descriptor = kpPYc30;
        }

        @Override // p739yb.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public final RFQ3AA8 deserialize(Bb.N1vNRFSd decoder) {
            int i10;
            List list;
            List list2;
            XbU7b xbU7b;
            Bv3FS bv3FS;
            int i11;
            String str;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Ab.XbU7b xbU7b2 = descriptor;
            Bb.RFQ3AA8 rfq3aa8ELbhX59K = decoder.eLbhX59K(xbU7b2);
            p739yb.AAnYcst[] aAnYcstArr = RFQ3AA8.rjljd6i;
            int i12 = 5;
            if (rfq3aa8ELbhX59K.rjljd6i()) {
                HUwff hUwff = HUwff.eszJ2B0a;
                String str4 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 0, hUwff, null);
                String str5 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 1, hUwff, null);
                int iIvfTYNl = rfq3aa8ELbhX59K.ivfTYNl(xbU7b2, 2);
                String str6 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 3, hUwff, null);
                Bv3FS bv3FS2 = (Bv3FS) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 4, Bv3FS.MY3jR.eszJ2B0a, null);
                XbU7b xbU7b3 = (XbU7b) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 5, XbU7b.MY3jR.eszJ2B0a, null);
                List list3 = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 6, aAnYcstArr[6], null);
                list = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 7, aAnYcstArr[7], null);
                str3 = str6;
                xbU7b = xbU7b3;
                bv3FS = bv3FS2;
                list2 = list3;
                i10 = iIvfTYNl;
                i11 = 255;
                str2 = str5;
                str = str4;
            } else {
                boolean z10 = true;
                int iIvfTYNl2 = 0;
                List list4 = null;
                List list5 = null;
                XbU7b xbU7b4 = null;
                String str7 = null;
                String str8 = null;
                String str9 = null;
                int i13 = 0;
                Bv3FS bv3FS3 = null;
                while (z10) {
                    int iC1pvtY = rfq3aa8ELbhX59K.c1pvtY(xbU7b2);
                    switch (iC1pvtY) {
                        case -1:
                            z10 = false;
                            break;
                        case 0:
                            str7 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 0, HUwff.eszJ2B0a, str7);
                            i13 |= 1;
                            i12 = 5;
                            break;
                        case 1:
                            str8 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 1, HUwff.eszJ2B0a, str8);
                            i13 |= 2;
                            i12 = 5;
                            break;
                        case 2:
                            iIvfTYNl2 = rfq3aa8ELbhX59K.ivfTYNl(xbU7b2, 2);
                            i13 |= 4;
                            i12 = 5;
                            break;
                        case 3:
                            str9 = (String) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 3, HUwff.eszJ2B0a, str9);
                            i13 |= 8;
                            i12 = 5;
                            break;
                        case 4:
                            bv3FS3 = (Bv3FS) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 4, Bv3FS.MY3jR.eszJ2B0a, bv3FS3);
                            i13 |= 16;
                            i12 = 5;
                            break;
                        case 5:
                            xbU7b4 = (XbU7b) rfq3aa8ELbhX59K.fk0tr(xbU7b2, i12, XbU7b.MY3jR.eszJ2B0a, xbU7b4);
                            i13 |= 32;
                            break;
                        case 6:
                            list5 = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 6, aAnYcstArr[6], list5);
                            i13 |= 64;
                            break;
                        case 7:
                            list4 = (List) rfq3aa8ELbhX59K.fk0tr(xbU7b2, 7, aAnYcstArr[7], list4);
                            i13 |= 128;
                            break;
                        default:
                            throw new p739yb.AXWzg4r(iC1pvtY);
                    }
                }
                i10 = iIvfTYNl2;
                list = list4;
                list2 = list5;
                xbU7b = xbU7b4;
                bv3FS = bv3FS3;
                i11 = i13;
                str = str7;
                str2 = str8;
                str3 = str9;
            }
            rfq3aa8ELbhX59K.aXYSYCVY(xbU7b2);
            return new RFQ3AA8(i11, str, str2, i10, str3, bv3FS, xbU7b, list2, list, null);
        }

        @Override // Cb.GMtmhHQ
        public final p739yb.AAnYcst[] childSerializers() {
            p739yb.AAnYcst[] aAnYcstArr = RFQ3AA8.rjljd6i;
            HUwff hUwff = HUwff.eszJ2B0a;
            return new p739yb.AAnYcst[]{p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(hUwff), RNKsLmd.eszJ2B0a, p768zb.MY3jR.mTWLV(hUwff), p768zb.MY3jR.mTWLV(Bv3FS.MY3jR.eszJ2B0a), p768zb.MY3jR.mTWLV(XbU7b.MY3jR.eszJ2B0a), p768zb.MY3jR.mTWLV(aAnYcstArr[6]), p768zb.MY3jR.mTWLV(aAnYcstArr[7])};
        }

        @Override // p739yb.VI3TfJlk
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public final void serialize(Bb.XbU7b encoder, RFQ3AA8 value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            Ab.XbU7b xbU7b = descriptor;
            Bb.LNd998w lNd998wELbhX59K = encoder.eLbhX59K(xbU7b);
            RFQ3AA8.osx7Pl0E(value, lNd998wELbhX59K, xbU7b);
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

    public /* synthetic */ RFQ3AA8(int i10, String str, String str2, int i11, String str3, Bv3FS bv3FS, XbU7b xbU7b, List list, List list2, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.tags = null;
        } else {
            this.tags = str;
        }
        if ((i10 & 2) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i10 & 4) == 0) {
            this.id = 0;
        } else {
            this.id = i11;
        }
        if ((i10 & 8) == 0) {
            this.seoUrl = null;
        } else {
            this.seoUrl = str3;
        }
        if ((i10 & 16) == 0) {
            this.tagViewLayoutModel = null;
        } else {
            this.tagViewLayoutModel = bv3FS;
        }
        if ((i10 & 32) == 0) {
            this.tagItemLayoutModel = null;
        } else {
            this.tagItemLayoutModel = xbU7b;
        }
        if ((i10 & 64) == 0) {
            this.superCashGameV4List = null;
        } else {
            this.superCashGameV4List = list;
        }
        if ((i10 & 128) == 0) {
            this.campaignDataList = null;
        } else {
            this.campaignDataList = list2;
        }
    }

    public static final /* synthetic */ void osx7Pl0E(RFQ3AA8 self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        p739yb.AAnYcst[] aAnYcstArr = rjljd6i;
        if (output.rtsRj(serialDesc, 0) || self.tags != null) {
            output.uTIfLNK0(serialDesc, 0, HUwff.eszJ2B0a, self.tags);
        }
        if (output.rtsRj(serialDesc, 1) || self.title != null) {
            output.uTIfLNK0(serialDesc, 1, HUwff.eszJ2B0a, self.title);
        }
        if (output.rtsRj(serialDesc, 2) || self.id != 0) {
            output.eTQUrp(serialDesc, 2, self.id);
        }
        if (output.rtsRj(serialDesc, 3) || self.seoUrl != null) {
            output.uTIfLNK0(serialDesc, 3, HUwff.eszJ2B0a, self.seoUrl);
        }
        if (output.rtsRj(serialDesc, 4) || self.tagViewLayoutModel != null) {
            output.uTIfLNK0(serialDesc, 4, Bv3FS.MY3jR.eszJ2B0a, self.tagViewLayoutModel);
        }
        if (output.rtsRj(serialDesc, 5) || self.tagItemLayoutModel != null) {
            output.uTIfLNK0(serialDesc, 5, XbU7b.MY3jR.eszJ2B0a, self.tagItemLayoutModel);
        }
        if (output.rtsRj(serialDesc, 6) || self.superCashGameV4List != null) {
            output.uTIfLNK0(serialDesc, 6, aAnYcstArr[6], self.superCashGameV4List);
        }
        if (!output.rtsRj(serialDesc, 7) && self.campaignDataList == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 7, aAnYcstArr[7], self.campaignDataList);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final List getCampaignDataList() {
        return this.campaignDataList;
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
    public final List getSuperCashGameV4List() {
        return this.superCashGameV4List;
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: from getter */
    public final String getTags() {
        return this.tags;
    }

    /* JADX INFO: renamed from: zDWsfFRp, reason: from getter */
    public final Bv3FS getTagViewLayoutModel() {
        return this.tagViewLayoutModel;
    }
}
