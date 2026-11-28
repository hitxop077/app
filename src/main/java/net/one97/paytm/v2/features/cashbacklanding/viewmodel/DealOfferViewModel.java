package net.one97.paytm.v2.features.cashbacklanding.viewmodel;

import Tp.N1vNRFSd;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.CashbackAllCards;
import net.one97.paytm.common.entity.vipcashback.GratificationSummaryData;
import net.one97.paytm.common.entity.vipcashback.RedemptionMetaData;
import net.one97.paytm.common.entity.vipcashback.ScratchCard;
import net.one97.paytm.common.entity.vipcashback.ScratchCardSectionListData;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.repo.W7Cnq5;
import net.one97.paytm.vipcashback.helper.HicDZW;
import net.one97.paytm.vipcashback.helper.XbU7b;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;
import p781zp.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 ¤\u00012\u00020\u00012\u00020\u0002:\u0002¥\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\rJ+\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0016j\b\u0012\u0004\u0012\u00020\u0007`\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b \u0010!J%\u0010$\u001a\u00020\u00132\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\"0\u0016j\b\u0012\u0004\u0012\u00020\"`\u0017¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0&H\u0016¢\u0006\u0004\b*\u0010)J\r\u0010+\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u001cJ\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0&H\u0016¢\u0006\u0004\b.\u0010)J\r\u0010/\u001a\u00020\u000b¢\u0006\u0004\b/\u0010,J\u0017\u00100\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010&H\u0016¢\u0006\u0004\b0\u0010)J\u000f\u00101\u001a\u00020\u0013H\u0016¢\u0006\u0004\b1\u0010\u0004J\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u001d0&2\u0006\u00102\u001a\u00020\u0010H\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0010¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0013¢\u0006\u0004\b7\u0010\u0004J\r\u00108\u001a\u00020\u0013¢\u0006\u0004\b8\u0010\u0004J\r\u00109\u001a\u00020\u0013¢\u0006\u0004\b9\u0010\u0004J\u0015\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u0005¢\u0006\u0004\b;\u0010\u001cJ\u0015\u0010=\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u0005¢\u0006\u0004\b=\u0010\u001cJ\u001f\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b?\u0010@J=\u0010C\u001a\u00020\u00132\u0016\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0016j\b\u0012\u0004\u0012\u00020\u0007`\u00172\u0016\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0016j\b\u0012\u0004\u0012\u00020\u0005`\u0017¢\u0006\u0004\bC\u0010DJ'\u0010I\u001a\u00020\u00132\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010E2\b\b\u0002\u0010H\u001a\u00020\u000b¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0013¢\u0006\u0004\bK\u0010\u0004J=\u0010M\u001a\u00020\u00132\u0016\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\"0\u0016j\b\u0012\u0004\u0012\u00020\"`\u00172\u0016\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0016j\b\u0012\u0004\u0012\u00020\u0007`\u0017¢\u0006\u0004\bM\u0010DJ!\u0010P\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010\u00052\b\u0010O\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u0005¢\u0006\u0004\bR\u0010SJ\u001d\u0010T\u001a\u0012\u0012\u0004\u0012\u00020\"0\u0016j\b\u0012\u0004\u0012\u00020\"`\u0017¢\u0006\u0004\bT\u0010\u0019J1\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100V2\u0016\u0010U\u001a\u0012\u0012\u0004\u0012\u00020\"0\u0016j\b\u0012\u0004\u0012\u00020\"`\u0017¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u0013¢\u0006\u0004\bY\u0010\u0004J\r\u0010Z\u001a\u00020\u0013¢\u0006\u0004\bZ\u0010\u0004J\u0015\u0010[\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b[\u0010\u001cR&\u0010^\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0016j\b\u0012\u0004\u0012\u00020\u0007`\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R&\u0010`\u001a\u0012\u0012\u0004\u0012\u00020\"0\u0016j\b\u0012\u0004\u0012\u00020\"`\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0018\u0010c\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010bR\u0016\u0010g\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010bR\u0016\u0010j\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010m\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010,\"\u0004\bn\u0010oR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010b\u001a\u0004\bq\u0010r\"\u0004\bs\u0010\u001cR4\u0010{\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0V0t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR(\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00100t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010v\u001a\u0004\b}\u0010x\"\u0004\b~\u0010zR*\u0010\u0087\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0091\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010lR6\u0010\u0095\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0016j\b\u0012\u0004\u0012\u00020\u0005`\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010]\u001a\u0005\b\u0093\u0001\u0010\u0019\"\u0005\b\u0094\u0001\u0010%R1\u0010\u009c\u0001\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R&\u0010 \u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010b\u001a\u0005\b\u009e\u0001\u0010r\"\u0005\b\u009f\u0001\u0010\u001cR&\u0010¢\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b¡\u0001\u0010l\u001a\u0005\b¢\u0001\u0010,\"\u0005\b£\u0001\u0010o¨\u0006¦\u0001"}, d2 = {"Lnet/one97/paytm/v2/features/cashbacklanding/viewmodel/DealOfferViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lzp/MY3jR;", "<init>", "()V", "", "dummyScId", "Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", "mO2eijT", "(Ljava/lang/String;)Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;", BaseViewModel.PaymentType.CARD, "", "cS1hSU", "(Lnet/one97/paytm/common/entity/vipcashback/ScratchCard;)Z", "hOufK", "", "", Item.CTA_URL_TYPE_MAP, "key", "", "aaT6EaG", "(Ljava/util/Map;Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "vtWRdB6", "()Ljava/util/ArrayList;", "offerTag", "ajI4U", "(Ljava/lang/String;)V", "", "response", "isFirstCall", "rGuJugJ", "(Ljava/lang/Object;Z)V", "Lnet/one97/paytm/v2/features/cashbacklanding/model/RFQ3AA8;", "list", "p5ixf7A", "(Ljava/util/ArrayList;)V", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/paytm/vipcashback/helper/XbU7b;", "pCNha", "()Landroidx/lifecycle/ZKBAd;", "ivfTYNl", "zY0gbzI", "()Z", "g6RGH0", "u4hrVG5i", "lAA5v0F", "xtDvlagA", "kuaYnerb", "pos", "zDWsfFRp", "(I)Landroidx/lifecycle/ZKBAd;", "kHUok5hr", "()I", "o8XBpFs", "nTsRtF9", "lJEvO", "scratchCardIds", "mbqfW", "dealIds", "zqwV0", "isDummy", "hk3cm", "(ZLjava/lang/String;)V", "scratchCardList", "scratchCardIdsList", "m8rcW6", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "luckyWheelItemList", "isSpinTheWheelFromPPSValue", "ahxwvx7", "(Ljava/util/List;Z)V", "aJzbOa5L", "dealDataList", "vZ7b2", "uniqueId", "status", "rJZoEBN", "(Ljava/lang/String;Ljava/lang/String;)V", "fxjjp3L", "(Ljava/lang/String;)Ljava/lang/String;", "lLajV96G", "scratchCards", "Lkotlin/Pair;", "t6NhO2", "(Ljava/util/ArrayList;)Lkotlin/Pair;", "kwniG", "eGN7m5", "i8UtiT", "njNibPNp", "Ljava/util/ArrayList;", "data", "vo5p9AUA", "previousList", "gmzPK", "Ljava/lang/String;", "excludedIds", "zYD7SXW6", "beforeTime", "xINpNt2d", "offerType", "fdmP9GD", "I", "itemClickPosition", "vskcqLTQ", "Z", "isDummyItem", "setDummyItem", "(Z)V", "pz7TsV", "getDummyScId", "()Ljava/lang/String;", "setDummyScId", "Landroidx/lifecycle/AfGFIA;", "dNE3s", "Landroidx/lifecycle/AfGFIA;", "dQccS3", "()Landroidx/lifecycle/AfGFIA;", "setScratchCardListEvent", "(Landroidx/lifecycle/AfGFIA;)V", "scratchCardListEvent", "i2VlO", "rOicYIrx", "setScratchCardListErrorEvent", "scratchCardListErrorEvent", "Lnet/one97/paytm/v2/repo/W7Cnq5;", "zigsCJW", "Lnet/one97/paytm/v2/repo/W7Cnq5;", "lRish", "()Lnet/one97/paytm/v2/repo/W7Cnq5;", "setRepository", "(Lnet/one97/paytm/v2/repo/W7Cnq5;)V", "repository", "LJp/MY3jR;", "ca3iT", "LJp/MY3jR;", "pYrsb", "()LJp/MY3jR;", "setBasicObservable", "(LJp/MY3jR;)V", "basicObservable", "bBHqyf", "isRefresh", "xnFvJEz", "getScratchCardIdList", "setScratchCardIdList", "scratchCardIdList", "cOkM2", "Ljava/util/List;", "xaBTL6e", "()Ljava/util/List;", "setLuckyWheelList", "(Ljava/util/List;)V", "luckyWheelList", "sRtu3PUY", "znIff", "jcL6PiUV", "dealIdsList", "ytgMq", "isSpinTheWheelFromPPS", "setSpinTheWheelFromPPS", "lw3QOa", "MY3jR", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DealOfferViewModel extends Q5YIo implements MY3jR {
    public static final int qLTwSRg = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean isRefresh;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public List luckyWheelList;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int itemClickPosition;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String excludedIds;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isDummyItem;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isSpinTheWheelFromPPS;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String beforeTime;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public W7Cnq5 repository;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ArrayList data = new ArrayList();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList previousList = new ArrayList();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String offerType = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String dummyScId = "";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public AfGFIA scratchCardListEvent = new AfGFIA();

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public AfGFIA scratchCardListErrorEvent = new AfGFIA();

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public Jp.MY3jR basicObservable = new Jp.MY3jR();

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ArrayList scratchCardIdList = new ArrayList();

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String dealIdsList = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            ArrayList<ScratchCard> scratchCardList;
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!(it2 instanceof XbU7b.RFQ3AA8)) {
                if (it2 instanceof XbU7b.N1vNRFSd) {
                    DealOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                    DealOfferViewModel.this.getScratchCardListErrorEvent().postValue(104);
                    return;
                } else if (it2 instanceof XbU7b.MY3jR) {
                    DealOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                    DealOfferViewModel.this.getScratchCardListErrorEvent().postValue(102);
                    return;
                } else {
                    if ((it2 instanceof XbU7b.AAnYcst) && DealOfferViewModel.this.previousList.size() == 0) {
                        DealOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                        return;
                    }
                    return;
                }
            }
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
            DealOfferViewModel.this.rGuJugJ(objEszJ2B0a, true);
            if (objEszJ2B0a instanceof CashbackAllCards) {
                String str = DealOfferViewModel.this.offerType;
                int iRjljd6i = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iRjljd6i);
                if (Intrinsics.areEqual(str, sb2.toString())) {
                    CashbackAllCards cashbackAllCards = (CashbackAllCards) objEszJ2B0a;
                    ScratchCardSectionListData scratchCardSectionListData = cashbackAllCards.data;
                    if (scratchCardSectionListData == null || (scratchCardList = scratchCardSectionListData.getScratchCardList()) == null || scratchCardList.size() != 20) {
                        AfGFIA scratchCardListEvent = DealOfferViewModel.this.getScratchCardListEvent();
                        ArrayList arrayList = DealOfferViewModel.this.previousList;
                        scratchCardListEvent.postValue(new Pair(Integer.valueOf(arrayList != null ? arrayList.size() : 0), Boolean.FALSE));
                    } else {
                        AfGFIA scratchCardListEvent2 = DealOfferViewModel.this.getScratchCardListEvent();
                        ArrayList arrayList2 = DealOfferViewModel.this.previousList;
                        Integer numValueOf = Integer.valueOf(arrayList2 != null ? arrayList2.size() : 0);
                        ScratchCardSectionListData scratchCardSectionListData2 = cashbackAllCards.data;
                        scratchCardListEvent2.postValue(new Pair(numValueOf, Boolean.valueOf(scratchCardSectionListData2 != null ? scratchCardSectionListData2.getIsNext() : false)));
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd {
        public RFQ3AA8() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(XbU7b it2) {
            ArrayList<ScratchCard> scratchCardList;
            Intrinsics.checkNotNullParameter(it2, "it");
            if (!(it2 instanceof XbU7b.RFQ3AA8)) {
                if (it2 instanceof XbU7b.N1vNRFSd) {
                    DealOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                    return;
                }
                if (it2 instanceof XbU7b.MY3jR) {
                    DealOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                    return;
                } else {
                    if ((it2 instanceof XbU7b.AAnYcst) && DealOfferViewModel.this.previousList.size() == 0) {
                        DealOfferViewModel.this.getBasicObservable().ivfTYNl().setValue(it2);
                        return;
                    }
                    return;
                }
            }
            Object objEszJ2B0a = ((XbU7b.RFQ3AA8) it2).eszJ2B0a();
            DealOfferViewModel.this.rGuJugJ(objEszJ2B0a, false);
            if (objEszJ2B0a instanceof CashbackAllCards) {
                String str = DealOfferViewModel.this.offerType;
                int iRjljd6i = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iRjljd6i);
                if (Intrinsics.areEqual(str, sb2.toString())) {
                    CashbackAllCards cashbackAllCards = (CashbackAllCards) objEszJ2B0a;
                    ScratchCardSectionListData scratchCardSectionListData = cashbackAllCards.data;
                    if (scratchCardSectionListData == null || (scratchCardList = scratchCardSectionListData.getScratchCardList()) == null || scratchCardList.size() != 20) {
                        AfGFIA scratchCardListEvent = DealOfferViewModel.this.getScratchCardListEvent();
                        ArrayList arrayList = DealOfferViewModel.this.previousList;
                        scratchCardListEvent.postValue(new Pair(Integer.valueOf(arrayList != null ? arrayList.size() : 0), Boolean.FALSE));
                    } else {
                        AfGFIA scratchCardListEvent2 = DealOfferViewModel.this.getScratchCardListEvent();
                        ArrayList arrayList2 = DealOfferViewModel.this.previousList;
                        Integer numValueOf = Integer.valueOf(arrayList2 != null ? arrayList2.size() : 0);
                        ScratchCardSectionListData scratchCardSectionListData2 = cashbackAllCards.data;
                        scratchCardListEvent2.postValue(new Pair(numValueOf, Boolean.valueOf(scratchCardSectionListData2 != null ? scratchCardSectionListData2.getIsNext() : false)));
                    }
                }
            }
        }
    }

    public static final boolean bbHLTg0(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.zDWsfFRp() != Zp.RFQ3AA8.MY3jR.eszJ2B0a.osx7Pl0E();
    }

    public static final boolean eeGvX4e(Set set, ScratchCard it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getScratchCardStatus(), Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn()) && !set.contains(it2.getRedemptionType());
    }

    public static final boolean gUh8W(String str, Item item) {
        return Intrinsics.areEqual(item != null ? item.getUniqueId() : null, str);
    }

    public static final boolean kYt7w(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ void mnnFu(DealOfferViewModel dealOfferViewModel, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        dealOfferViewModel.ahxwvx7(list, z10);
    }

    public static final boolean uGNMI(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean ygu2r(ScratchCard it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getScratchCardStatus(), Zp.RFQ3AA8.HicDZW.eszJ2B0a.dUI84());
    }

    public final void aJzbOa5L() {
        p5ixf7A(this.previousList);
        CollectionsKt.removeAll((List) this.data, new Function1() { // from class: vp.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DealOfferViewModel.ygu2r((ScratchCard) obj));
            }
        });
        List list = this.luckyWheelList;
        if ((list != null ? list.size() : 0) > 0) {
            vZ7b2(this.previousList, this.data);
        }
    }

    public final void aaT6EaG(Map map, String key) {
        map.put(key, Integer.valueOf(((Number) map.getOrDefault(key, 0)).intValue() + 1));
    }

    public final void ahxwvx7(List luckyWheelItemList, boolean isSpinTheWheelFromPPSValue) {
        this.isSpinTheWheelFromPPS = isSpinTheWheelFromPPSValue;
        this.luckyWheelList = luckyWheelItemList;
    }

    @Override // p781zp.MY3jR
    public void ajI4U(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        this.isRefresh = true;
        this.isDummyItem = false;
        this.basicObservable.eszJ2B0a().setValue(Boolean.FALSE);
        g6RGH0(offerTag);
    }

    public final boolean cS1hSU(ScratchCard card) {
        RedemptionMetaData redemptionMetaData;
        String amount;
        return ("COLLECTIBLE".equals(card.getRedemptionType()) || "SUPERCASH_GAME".equals(card.getRedemptionType()) || (redemptionMetaData = card.getRedemptionMetaData()) == null || (amount = redemptionMetaData.getAmount()) == null || !amount.equals("0")) ? false : true;
    }

    /* JADX INFO: renamed from: dQccS3, reason: from getter */
    public final AfGFIA getScratchCardListEvent() {
        return this.scratchCardListEvent;
    }

    public final void eGN7m5() {
        this.basicObservable.osx7Pl0E(new AfGFIA());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    public final String fxjjp3L(String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Iterator it2 = this.previousList.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) it2.next()).rtsRj(), uniqueId)) {
                if (i10 == -1) {
                    return "";
                }
                return String.valueOf(i10);
            }
            i10++;
        }
        i10 = -1;
        if (i10 == -1) {
            return "";
        }
        return String.valueOf(i10);
    }

    @Override // p781zp.MY3jR
    public void g6RGH0(String offerTag) {
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        this.offerType = offerTag;
        lRish().eszJ2B0a(null, null, Boolean.TRUE, this.dealIdsList).observeForever(new AAnYcst());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    public final boolean hOufK(ScratchCard card) {
        String redemptionType;
        long j10;
        String amount;
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        String redemptionType2 = card.getRedemptionType();
        Intrinsics.checkNotNullExpressionValue(redemptionType2, "getRedemptionType(...)");
        if (!companion.rCZ0V(redemptionType2) || (redemptionType = card.getRedemptionType()) == null || Intrinsics.areEqual(redemptionType, "COINS") || Intrinsics.areEqual(redemptionType, Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.osx7Pl0E()) || Intrinsics.areEqual(redemptionType, "GOLDCOINS")) {
            return false;
        }
        RedemptionMetaData redemptionMetaData = card.getRedemptionMetaData();
        if (redemptionMetaData == null || (amount = redemptionMetaData.getAmount()) == null) {
            j10 = 0;
        } else {
            if (amount.length() == 0) {
                amount = null;
            }
            if (amount != null) {
                j10 = (long) Double.parseDouble(amount);
            } else {
                j10 = 0;
            }
        }
        return j10 >= ((long) N1vNRFSd.eszJ2B0a.ydGaB1bU());
    }

    public final void hk3cm(boolean isDummy, String dummyScId) {
        Intrinsics.checkNotNullParameter(dummyScId, "dummyScId");
        this.isDummyItem = isDummy;
        this.dummyScId = dummyScId;
    }

    public final void i8UtiT(String dummyScId) {
        Intrinsics.checkNotNullParameter(dummyScId, "dummyScId");
        this.data.add(0, mO2eijT(dummyScId));
    }

    @Override // p781zp.MY3jR
    public ZKBAd ivfTYNl() {
        return this.basicObservable.eLbhX59K();
    }

    public final void jcL6PiUV(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dealIdsList = str;
    }

    /* JADX INFO: renamed from: kHUok5hr, reason: from getter */
    public final int getItemClickPosition() {
        return this.itemClickPosition;
    }

    @Override // p781zp.MY3jR
    public void kuaYnerb() {
        AfGFIA afGFIAELbhX59K = this.basicObservable.eLbhX59K();
        Boolean bool = Boolean.TRUE;
        afGFIAELbhX59K.setValue(bool);
        lRish().eszJ2B0a(this.excludedIds, this.beforeTime, bool, "").observeForever(new RFQ3AA8());
    }

    public final void kwniG() {
        Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
        final Set of2 = SetsKt.setOf((Object[]) new String[]{mY3jR.osx7Pl0E(), mY3jR.eszJ2B0a(), mY3jR.zDWsfFRp(), mY3jR.ivfTYNl(), "COINS", "UPI", "PPBL", "GV_CASHBACK", "PG_CASHBACK", "COLLECTIBLE", "MGV", "SUPERCASH_GAME", "GOLDCOINS"});
        ArrayList arrayList = this.data;
        final Function1 function1 = new Function1() { // from class: vp.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DealOfferViewModel.eeGvX4e(of2, (ScratchCard) obj));
            }
        };
        arrayList.removeIf(new Predicate() { // from class: vp.GU39Hcg
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DealOfferViewModel.uGNMI(function1, obj);
            }
        });
    }

    public final boolean lAA5v0F() {
        return Intrinsics.areEqual(this.basicObservable.eszJ2B0a().getValue(), Boolean.TRUE);
    }

    public final void lJEvO() {
        this.scratchCardListErrorEvent = new AfGFIA();
    }

    /* JADX INFO: renamed from: lLajV96G, reason: from getter */
    public final ArrayList getPreviousList() {
        return this.previousList;
    }

    public final W7Cnq5 lRish() {
        W7Cnq5 w7Cnq5 = this.repository;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repository");
        return null;
    }

    public final void m8rcW6(ArrayList scratchCardList, ArrayList scratchCardIdsList) {
        Intrinsics.checkNotNullParameter(scratchCardList, "scratchCardList");
        Intrinsics.checkNotNullParameter(scratchCardIdsList, "scratchCardIdsList");
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : scratchCardList) {
                if (scratchCardIdsList.contains(((ScratchCard) obj).getId())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = scratchCardIdsList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (Intrinsics.areEqual(((ScratchCard) obj2).getId(), str)) {
                        arrayList3.add(obj2);
                    }
                }
                CollectionsKt.addAll(arrayList2, arrayList3);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            scratchCardList.removeAll(arrayList);
            scratchCardList.addAll(0, arrayList2);
        } catch (Exception unused) {
        }
    }

    public final ScratchCard mO2eijT(String dummyScId) {
        ScratchCard scratchCard = new ScratchCard();
        scratchCard.setScratchCardStatus(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn());
        Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
        scratchCard.setRedemptionType(mY3jR.eszJ2B0a());
        scratchCard.setDisplayType(Zp.RFQ3AA8.LNd998w.eszJ2B0a.eszJ2B0a());
        scratchCard.setDummyCard(Boolean.TRUE);
        scratchCard.setId(dummyScId);
        RedemptionMetaData redemptionMetaData = new RedemptionMetaData();
        redemptionMetaData.setRedemptionType(mY3jR.eszJ2B0a());
        redemptionMetaData.setAmount("0");
        scratchCard.setRedemptionMetaData(redemptionMetaData);
        return scratchCard;
    }

    public final void mbqfW(String scratchCardIds) {
        Intrinsics.checkNotNullParameter(scratchCardIds, "scratchCardIds");
        this.scratchCardIdList.addAll(StringsKt.split$default((CharSequence) scratchCardIds, new String[]{","}, false, 0, 6, (Object) null));
    }

    public final void nTsRtF9() {
        this.scratchCardListEvent = new AfGFIA();
    }

    public final void o8XBpFs() {
        this.basicObservable.aXYSYCVY().setValue(null);
    }

    public final void p5ixf7A(ArrayList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it2 = list.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) next).zDWsfFRp() == Zp.RFQ3AA8.MY3jR.eszJ2B0a.osx7Pl0E()) {
                it2.remove();
            }
        }
    }

    @Override // p781zp.MY3jR
    public ZKBAd pCNha() {
        return this.basicObservable.ivfTYNl();
    }

    /* JADX INFO: renamed from: pYrsb, reason: from getter */
    public final Jp.MY3jR getBasicObservable() {
        return this.basicObservable;
    }

    /* JADX WARN: Code duplicated, block: B:193:0x0322 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[LOOP:1: B:58:0x00f0->B:197:?, LOOP_END, SYNTHETIC] */
    public final void rGuJugJ(Object response, boolean isFirstCall) {
        String strJoin;
        net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8;
        net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa9;
        String groupId;
        ArrayList<Long> arrayList;
        GratificationSummaryData gratificationSummaryData;
        ArrayList<GratificationSummaryData> gratificationSummary;
        this.basicObservable.eLbhX59K().setValue(Boolean.FALSE);
        if (response instanceof CashbackAllCards) {
            if (this.isDummyItem && isFirstCall) {
                ScratchCard scratchCardMO2eijT = mO2eijT(this.dummyScId);
                CashbackAllCards cashbackAllCards = (CashbackAllCards) response;
                ScratchCardSectionListData scratchCardSectionListData = cashbackAllCards.data;
                ArrayList<ScratchCard> scratchCardList = scratchCardSectionListData != null ? scratchCardSectionListData.getScratchCardList() : null;
                if (scratchCardList != null) {
                    scratchCardList.add(0, scratchCardMO2eijT);
                } else {
                    ScratchCardSectionListData scratchCardSectionListData2 = new ScratchCardSectionListData();
                    scratchCardSectionListData2.setScratchCardList(CollectionsKt.arrayListOf(scratchCardMO2eijT));
                    cashbackAllCards.data = scratchCardSectionListData2;
                }
            }
            CashbackAllCards cashbackAllCards2 = (CashbackAllCards) response;
            ScratchCardSectionListData scratchCardSectionListData3 = cashbackAllCards2.data;
            if (scratchCardSectionListData3 == null) {
                this.basicObservable.ivfTYNl().setValue(new XbU7b.LNd998w());
                return;
            }
            if (((scratchCardSectionListData3 == null || (gratificationSummary = scratchCardSectionListData3.getGratificationSummary()) == null) ? 0 : gratificationSummary.size()) > 0) {
                AfGFIA afGFIAZDWsfFRp = this.basicObservable.zDWsfFRp();
                ArrayList<GratificationSummaryData> gratificationSummary2 = cashbackAllCards2.data.getGratificationSummary();
                afGFIAZDWsfFRp.setValue((gratificationSummary2 == null || (gratificationSummaryData = gratificationSummary2.get(0)) == null) ? null : gratificationSummaryData.getTotalAmount());
            }
            ScratchCardSectionListData scratchCardSectionListData4 = cashbackAllCards2.data;
            if ((scratchCardSectionListData4 != null ? scratchCardSectionListData4.getExcludedIds() : null) != null) {
                ScratchCardSectionListData scratchCardSectionListData5 = cashbackAllCards2.data;
                if (scratchCardSectionListData5 == null || (arrayList = scratchCardSectionListData5.getExcludedIds()) == null) {
                    arrayList = new ArrayList<>();
                }
                strJoin = TextUtils.join(",", arrayList);
            } else {
                strJoin = null;
            }
            this.excludedIds = strJoin;
            ScratchCardSectionListData scratchCardSectionListData6 = cashbackAllCards2.data;
            this.beforeTime = String.valueOf(scratchCardSectionListData6 != null ? scratchCardSectionListData6.getBeforeTime() : null);
            ScratchCardSectionListData scratchCardSectionListData7 = cashbackAllCards2.data;
            ArrayList<ScratchCard> scratchCardList2 = scratchCardSectionListData7 != null ? scratchCardSectionListData7.getScratchCardList() : null;
            String.valueOf(Zp.RFQ3AA8.AAnYcst.eszJ2B0a.rjljd6i());
            if (scratchCardList2 != null) {
                if (!this.scratchCardIdList.isEmpty()) {
                    m8rcW6(scratchCardList2, this.scratchCardIdList);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<ScratchCard> it2 = scratchCardList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                loop0: while (true) {
                    net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa10 = null;
                    while (true) {
                        if (!it2.hasNext()) {
                            break loop0;
                        }
                        ScratchCard next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        ScratchCard scratchCard = next;
                        String scratchCardStatus = scratchCard.getScratchCardStatus();
                        if (scratchCardStatus != null && scratchCardStatus.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.oZ7qYn())) {
                            int iZPJpxWz = CommonMethods.eszJ2B0a.ax4dV(scratchCard) ? Zp.RFQ3AA8.MY3jR.eszJ2B0a.zPJpxWz() : Zp.RFQ3AA8.MY3jR.eszJ2B0a.qLLw0g();
                            String id2 = scratchCard.getId();
                            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                            rfq3aa9 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(id2, null, null, null, null, iZPJpxWz, false, 64, null);
                            rfq3aa9.egsKh(scratchCard.getExpireAt());
                            String expiryText = scratchCard.getExpiryText();
                            if (expiryText == null) {
                                expiryText = null;
                            }
                            rfq3aa9.ceTXybVl(expiryText);
                            Boolean luckyDraw = scratchCard.getLuckyDraw();
                            rfq3aa9.aNB31q(luckyDraw != null ? luckyDraw.booleanValue() : false);
                            RedemptionMetaData redemptionMetaData = scratchCard.getRedemptionMetaData();
                            if (redemptionMetaData == null || (groupId = redemptionMetaData.getGroupId()) == null) {
                                groupId = null;
                            }
                            rfq3aa9.d3penA(groupId);
                            String redemptionMaxAmount = scratchCard.getRedemptionMaxAmount();
                            if (redemptionMaxAmount == null) {
                                redemptionMaxAmount = null;
                            }
                            rfq3aa9.m7KrVcu(redemptionMaxAmount);
                        } else {
                            String scratchCardStatus2 = scratchCard.getScratchCardStatus();
                            if (scratchCardStatus2 != null && scratchCardStatus2.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.zDWsfFRp())) {
                                String id3 = scratchCard.getId();
                                Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                                rfq3aa9 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(id3, null, null, scratchCard.getUnlockText(), null, Zp.RFQ3AA8.MY3jR.eszJ2B0a.ivfTYNl(), false, 64, null);
                                Boolean luckyDraw2 = scratchCard.getLuckyDraw();
                                rfq3aa9.aNB31q(luckyDraw2 != null ? luckyDraw2.booleanValue() : false);
                                String redemptionMaxAmount2 = scratchCard.getRedemptionMaxAmount();
                                if (redemptionMaxAmount2 == null) {
                                    redemptionMaxAmount2 = null;
                                }
                                rfq3aa9.m7KrVcu(redemptionMaxAmount2);
                                String unlockText = scratchCard.getUnlockText();
                                if (unlockText == null) {
                                    unlockText = null;
                                }
                                rfq3aa9.ceTXybVl(unlockText);
                            } else {
                                String scratchCardStatus3 = scratchCard.getScratchCardStatus();
                                if (scratchCardStatus3 != null && scratchCardStatus3.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.dUI84())) {
                                    String id4 = scratchCard.getId();
                                    if (id4 == null) {
                                        id4 = "";
                                    }
                                    rfq3aa8 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(id4, null, scratchCard.getBackgroundImage(), null, null, Zp.RFQ3AA8.MY3jR.eszJ2B0a.osx7Pl0E(), false);
                                    rfq3aa8.kOOHmYh(scratchCard.getReferenceId());
                                    rfq3aa8.akPTh9t(scratchCard.getRedemptionCtaDeeplink());
                                } else {
                                    String redemptionType = scratchCard.getRedemptionType();
                                    Zp.RFQ3AA8.N1vNRFSd.MY3jR mY3jR = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a;
                                    if (Intrinsics.areEqual(redemptionType, mY3jR.eszJ2B0a()) || Intrinsics.areEqual(redemptionType, "UPI") || Intrinsics.areEqual(redemptionType, "PPBL") || Intrinsics.areEqual(redemptionType, mY3jR.osx7Pl0E()) || Intrinsics.areEqual(redemptionType, "GV_CASHBACK") || Intrinsics.areEqual(redemptionType, "PG_CASHBACK")) {
                                        String scratchCardStatus4 = scratchCard.getScratchCardStatus();
                                        boolean z10 = (scratchCardStatus4 == null || scratchCardStatus4.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.ivfTYNl())) ? false : true;
                                        String offerIconUrl = scratchCard.getSourceMetaData().getOfferIconUrl();
                                        String earnedFor = scratchCard.getEarnedFor();
                                        RedemptionMetaData redemptionMetaData2 = scratchCard.getRedemptionMetaData();
                                        rfq3aa8 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, offerIconUrl, earnedFor, redemptionMetaData2 != null ? redemptionMetaData2.getAmount() : null, Zp.RFQ3AA8.MY3jR.eszJ2B0a.aXYSYCVY(), z10);
                                        rfq3aa8.hOK23P5(scratchCard.getCreatedAt());
                                        rfq3aa8.myMyVU(scratchCard.getId());
                                        rfq3aa8.jdF33N(scratchCard.getCashbackDestinationIconUrl());
                                        rfq3aa8.rrOpSI(scratchCard.getRedemptionText());
                                        rfq3aa8.gA0EO(scratchCard.getRedemptionCtaDeeplink());
                                        rfq3aa8.fk0tr(scratchCard.getRedemptionCtaText());
                                    } else if (Intrinsics.areEqual(redemptionType, "COINS")) {
                                        String scratchCardStatus5 = scratchCard.getScratchCardStatus();
                                        boolean z11 = (scratchCardStatus5 == null || scratchCardStatus5.equals(Zp.RFQ3AA8.HicDZW.eszJ2B0a.ivfTYNl())) ? false : true;
                                        String offerIconUrl2 = scratchCard.getSourceMetaData().getOfferIconUrl();
                                        String earnedFor2 = scratchCard.getEarnedFor();
                                        RedemptionMetaData redemptionMetaData3 = scratchCard.getRedemptionMetaData();
                                        rfq3aa8 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, offerIconUrl2, earnedFor2, redemptionMetaData3 != null ? redemptionMetaData3.getAmount() : null, Zp.RFQ3AA8.MY3jR.eszJ2B0a.eLbhX59K(), z11);
                                        rfq3aa8.myMyVU(scratchCard.getId());
                                        rfq3aa8.hOK23P5(scratchCard.getCreatedAt());
                                    }
                                }
                                rfq3aa10 = rfq3aa8;
                            }
                            if (rfq3aa10 != null) {
                                rfq3aa10.wZvYQ(scratchCard);
                                arrayList2.add(rfq3aa10);
                            }
                        }
                        rfq3aa10 = rfq3aa9;
                        if (rfq3aa10 != null) {
                            rfq3aa10.wZvYQ(scratchCard);
                            arrayList2.add(rfq3aa10);
                        }
                    }
                }
                if (this.isRefresh) {
                    this.data.clear();
                    ArrayList arrayList3 = this.previousList;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    this.isRefresh = false;
                }
                if (isFirstCall) {
                    CommonUtility.eszJ2B0a.pfHToxF(Integer.valueOf(!arrayList2.isEmpty() ? arrayList2.size() : 0));
                    List list = this.luckyWheelList;
                    if ((list != null ? list.size() : 0) > 0) {
                        vZ7b2(arrayList2, scratchCardList2);
                    } else {
                        p5ixf7A(arrayList2);
                    }
                }
                if (arrayList2.size() != 0) {
                    this.previousList.addAll(arrayList2);
                    if (this.data.size() != 0) {
                        this.basicObservable.aXYSYCVY().setValue(new XbU7b.RFQ3AA8(scratchCardList2));
                        if (!scratchCardList2.isEmpty()) {
                            CommonUtility.eszJ2B0a.pfHToxF(Integer.valueOf(scratchCardList2.size()));
                        }
                    }
                    this.data.addAll(scratchCardList2);
                    this.basicObservable.ivfTYNl().setValue(new XbU7b.RFQ3AA8(this.previousList));
                } else if (this.previousList.size() == 0) {
                    this.basicObservable.ivfTYNl().setValue(new XbU7b.LNd998w());
                }
            }
            AfGFIA afGFIAEszJ2B0a = this.basicObservable.eszJ2B0a();
            ScratchCardSectionListData scratchCardSectionListData8 = cashbackAllCards2.data;
            afGFIAEszJ2B0a.setValue(scratchCardSectionListData8 != null ? Boolean.valueOf(scratchCardSectionListData8.getIsNext()) : null);
        }
    }

    public final void rJZoEBN(final String uniqueId, String status) {
        List list;
        try {
            if (Intrinsics.areEqual(status, "complete") && (list = this.luckyWheelList) != null && (!list.isEmpty())) {
                List list2 = this.luckyWheelList;
                ArrayList arrayList = list2 != null ? new ArrayList(list2) : new ArrayList();
                final Function1 function1 = new Function1() { // from class: vp.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DealOfferViewModel.gUh8W(uniqueId, (Item) obj));
                    }
                };
                arrayList.removeIf(new Predicate() { // from class: vp.XbU7b
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return DealOfferViewModel.kYt7w(function1, obj);
                    }
                });
                this.luckyWheelList = arrayList;
            }
        } catch (Exception unused) {
            HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (status == null) {
                status = "";
            }
            if (uniqueId == null) {
                uniqueId = "";
            }
            hicDZWELbhX59K.logNonFatalExceptionFromCashback("removeLuckyWheelCard method triggered : Status =" + status + "Unique Id =" + uniqueId);
        }
    }

    /* JADX INFO: renamed from: rOicYIrx, reason: from getter */
    public final AfGFIA getScratchCardListErrorEvent() {
        return this.scratchCardListErrorEvent;
    }

    public final Pair t6NhO2(ArrayList scratchCards) {
        Intrinsics.checkNotNullParameter(scratchCards, "scratchCards");
        HashMap map = new HashMap();
        int i10 = 0;
        for (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 : SequencesKt.filter(CollectionsKt.asSequence(scratchCards), new Function1() { // from class: vp.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DealOfferViewModel.bbHLTg0((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) obj));
            }
        })) {
            ScratchCard scratchCardOyaOvpOs = rfq3aa8.oyaOvpOs();
            if (scratchCardOyaOvpOs != null) {
                if (Intrinsics.areEqual(scratchCardOyaOvpOs.getScratchCardStatus(), Zp.RFQ3AA8.HicDZW.eszJ2B0a.zDWsfFRp())) {
                    if (rfq3aa8.sMxPLer()) {
                        aaT6EaG(map, "LUCKY DRAW");
                    } else {
                        String scratchCardStatus = scratchCardOyaOvpOs.getScratchCardStatus();
                        aaT6EaG(map, scratchCardStatus != null ? scratchCardStatus : "");
                    }
                } else if (cS1hSU(scratchCardOyaOvpOs)) {
                    aaT6EaG(map, "BLNT");
                } else if (hOufK(scratchCardOyaOvpOs)) {
                    aaT6EaG(map, "GOLD_SCRATCH_CARD");
                } else {
                    String redemptionType = scratchCardOyaOvpOs.getRedemptionType();
                    aaT6EaG(map, redemptionType != null ? redemptionType : "");
                }
            }
            i10++;
        }
        return new Pair(new JSONObject(map).toString(), Integer.valueOf(i10));
    }

    @Override // p781zp.MY3jR
    public ZKBAd u4hrVG5i() {
        return this.basicObservable.eszJ2B0a();
    }

    public final void vZ7b2(ArrayList scratchCardList, ArrayList dealDataList) {
        int i10;
        Intrinsics.checkNotNullParameter(scratchCardList, "scratchCardList");
        Intrinsics.checkNotNullParameter(dealDataList, "dealDataList");
        List list = this.luckyWheelList;
        if (list != null) {
            for (Object obj : list) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                Item item = (Item) obj;
                net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, null, null, null, 0, false, 63, null);
                String bannerId = item.getBannerId();
                if (bannerId == null) {
                    bannerId = "";
                }
                rfq3aa8.myMyVU(bannerId);
                String uniqueId = item.getUniqueId();
                if (uniqueId == null) {
                    uniqueId = "";
                }
                rfq3aa8.kOOHmYh(uniqueId);
                rfq3aa8.sgXstV(item.getmImageUrl());
                rfq3aa8.akPTh9t(item.getUrl());
                rfq3aa8.gOqrBax(item.getSlotId());
                rfq3aa8.wtGiK9b(Zp.RFQ3AA8.MY3jR.eszJ2B0a.osx7Pl0E());
                ScratchCard scratchCard = new ScratchCard();
                String uniqueId2 = item.getUniqueId();
                if (uniqueId2 == null) {
                    uniqueId2 = "";
                }
                scratchCard.setReferenceId(uniqueId2);
                String bannerId2 = item.getBannerId();
                scratchCard.setId(bannerId2 != null ? bannerId2 : "");
                scratchCard.setBackgroundImage(this.isSpinTheWheelFromPPS ? item.getmAltImageUrl() : item.getmImageUrl());
                scratchCard.setRedemptionCtaDeeplink(item.getUrl());
                scratchCard.setRedemptionMetaData(new RedemptionMetaData());
                scratchCard.getRedemptionMetaData().setRedemptionType("SPIN_THE_WHEEL");
                scratchCard.setScratchCardStatus(Zp.RFQ3AA8.HicDZW.eszJ2B0a.dUI84());
                try {
                    String slotId = item.getSlotId();
                    Intrinsics.checkNotNullExpressionValue(slotId, "getSlotId(...)");
                    i10 = Integer.parseInt(slotId);
                } catch (Exception unused) {
                    net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().logNonFatalExceptionFromCashback("Received Slot id not integer " + item.getSlotId());
                    i10 = -1;
                }
                if (i10 < 0 || i10 >= scratchCardList.size()) {
                    scratchCardList.add(rfq3aa8);
                    dealDataList.add(scratchCard);
                } else {
                    scratchCardList.add(i10, rfq3aa8);
                    dealDataList.add(i10, scratchCard);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vtWRdB6, reason: from getter */
    public final ArrayList getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: xaBTL6e, reason: from getter */
    public final List getLuckyWheelList() {
        return this.luckyWheelList;
    }

    @Override // p781zp.MY3jR
    public ZKBAd xtDvlagA() {
        return this.basicObservable.zDWsfFRp();
    }

    @Override // p781zp.MY3jR
    public ZKBAd zDWsfFRp(int pos) {
        AfGFIA afGFIA = new AfGFIA();
        if (pos >= 0 && pos < this.previousList.size()) {
            Iterator it2 = this.data.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                String id2 = ((ScratchCard) it2.next()).getId();
                net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) CollectionsKt.getOrNull(this.previousList, pos);
                if (Intrinsics.areEqual(id2, rfq3aa8 != null ? rfq3aa8.rjljd6i() : null)) {
                    break;
                }
                i10++;
            }
            int i11 = i10 != -1 ? i10 : 0;
            this.itemClickPosition = i11;
            afGFIA.setValue(CollectionsKt.getOrNull(this.data, i11));
        }
        return afGFIA;
    }

    public final boolean zY0gbzI() {
        return Intrinsics.areEqual(this.basicObservable.eLbhX59K().getValue(), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: znIff, reason: from getter */
    public final String getDealIdsList() {
        return this.dealIdsList;
    }

    public final void zqwV0(String dealIds) {
        Intrinsics.checkNotNullParameter(dealIds, "dealIds");
        this.dealIdsList = dealIds;
    }
}
