package p672w2;

import G2.VI3TfJlk;
import V2.ChatChannelData;
import V2.Metadata;
import V2.ParticipantProfile;
import android.text.SpannableString;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.bean.BehaviourType;
import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.bean.ChatType;
import com.paytm.android.chat.bean.NamingBehaviour;
import com.paytm.android.chat.data.db.room.entry.DBUserEntry;
import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import com.paytm.android.chat.data.models.channels.base.MPCBaseChannel;
import com.paytm.android.chat.data.models.channels.membership.CPCMembership;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.GU39Hcg;
import com.paytm.android.chat.utils.SFMiYa;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p217h2.TPlO3;
import p217h2.TaggingSendbirdConfig;
import p217h2.ZnYtB8l;
import p497q7.Lx1jI;
import p701x2.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class U080F extends MPCBaseChannel {
    public Long aNB31q;
    public final Lazy akPTh9t;
    public Long bsO5Vo;
    public final Lazy bzHsCEa;
    public boolean c1pvtY;
    public Long ceTXybVl;
    public String d3penA;
    public boolean dUI84;
    public final Lazy dhljW;
    public boolean eImdmIyv;
    public String eLbhX59K;
    public boolean eTQUrp;
    public boolean egsKh;
    public String f4bPf;
    public Integer fIz14cTt;
    public String fk0tr;
    public String gA0EO;
    public final Lazy gOqrBax;
    public Boolean hOK23P5;
    public final Lazy htsFy;
    public String ivfTYNl;
    public boolean jAM6dcNA;
    public final Lazy jNLC3lHE;
    public int jdF33N;
    public final Lazy kOOHmYh;
    public Long m7KrVcu;
    public boolean mK94T;
    public String mTWLV;
    public Long myMyVU;
    public String n84TFkA9;
    public boolean nyeBEo;
    public String oZ7qYn;
    public final Lazy oqgjooY;
    public String osx7Pl0E;
    public long oyaOvpOs;
    public int q1ORKN;
    public List qLLw0g;
    public String rJCQt16;
    public boolean rjljd6i;
    public String rrOpSI;
    public String rtsRj;
    public byte[] sMxPLer;
    public MarkAsReadUpdateState sVizei;
    public MPCMessagePreview sgXstV;
    public long uTIfLNK0;
    public int uYRSwDm;
    public final Lazy wZvYQ;
    public ChannelMetaData wtGiK9b;
    public Long ydGaB1bU;
    public final Lazy yiLiUsMh;
    public int yxejkub;
    public BehaviourType z3luKc;
    public int zDWsfFRp;
    public MPCMessagePreview zPJpxWz;
    public static final AAnYcst pXVfQS = new AAnYcst(null);
    public static final int baBvqf = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U080F aXYSYCVY(p613u2.MY3jR channelWithUsers) {
            BehaviourType behaviourType;
            Intrinsics.checkNotNullParameter(channelWithUsers, "channelWithUsers");
            p582t2.MY3jR mY3jREszJ2B0a = channelWithUsers.eszJ2B0a();
            List listAXYSYCVY = channelWithUsers.aXYSYCVY();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAXYSYCVY, 10));
            Iterator it2 = listAXYSYCVY.iterator();
            while (it2.hasNext()) {
                arrayList.add(VI3TfJlk.sVizei.aXYSYCVY((DBUserEntry) it2.next()));
            }
            CPCSyncState cPCSyncStateZ3luKc = mY3jREszJ2B0a.z3luKc();
            String strEgsKh = mY3jREszJ2B0a.egsKh();
            CPCMembership cPCMembershipSMxPLer = mY3jREszJ2B0a.sMxPLer();
            int iMyMyVU = mY3jREszJ2B0a.myMyVU();
            String strQLLw0g = mY3jREszJ2B0a.qLLw0g();
            String strF4bPf = mY3jREszJ2B0a.f4bPf();
            boolean zFIz14cTt = mY3jREszJ2B0a.fIz14cTt();
            String strIvfTYNl = mY3jREszJ2B0a.ivfTYNl();
            byte[] bArrJdF33N = mY3jREszJ2B0a.jdF33N();
            Long lDUI84 = mY3jREszJ2B0a.dUI84();
            boolean zM7KrVcu = mY3jREszJ2B0a.m7KrVcu();
            Long lZDWsfFRp = mY3jREszJ2B0a.zDWsfFRp();
            MPCMessagePreview mPCMessagePreviewEImdmIyv = mY3jREszJ2B0a.eImdmIyv();
            MPCMessagePreview mPCMessagePreviewRtsRj = mY3jREszJ2B0a.rtsRj();
            int iBsO5Vo = mY3jREszJ2B0a.bsO5Vo();
            long jETQUrp = mY3jREszJ2B0a.eTQUrp();
            int iD3penA = mY3jREszJ2B0a.d3penA();
            int iCeTXybVl = mY3jREszJ2B0a.ceTXybVl();
            String strZPJpxWz = mY3jREszJ2B0a.zPJpxWz();
            String strOZ7qYn = mY3jREszJ2B0a.oZ7qYn();
            boolean zSgXstV = mY3jREszJ2B0a.sgXstV();
            String strRjljd6i = mY3jREszJ2B0a.rjljd6i();
            long jUYRSwDm = mY3jREszJ2B0a.uYRSwDm();
            String strYxejkub = mY3jREszJ2B0a.yxejkub();
            boolean zYdGaB1bU = mY3jREszJ2B0a.ydGaB1bU();
            boolean zANB31q = mY3jREszJ2B0a.aNB31q();
            boolean zSVizei = mY3jREszJ2B0a.sVizei();
            boolean zRrOpSI = mY3jREszJ2B0a.rrOpSI();
            boolean zHOK23P5 = mY3jREszJ2B0a.hOK23P5();
            int iMTWLV = mY3jREszJ2B0a.mTWLV();
            ChannelMetaData channelMetaDataMK94T = mY3jREszJ2B0a.mK94T();
            String strNyeBEo = mY3jREszJ2B0a.nyeBEo();
            String str = strNyeBEo == null ? "" : strNyeBEo;
            String strOsx7Pl0E = mY3jREszJ2B0a.osx7Pl0E();
            String str2 = strOsx7Pl0E == null ? "" : strOsx7Pl0E;
            ChannelMetaData channelMetaDataMK94T2 = mY3jREszJ2B0a.mK94T();
            if (channelMetaDataMK94T2 == null || (behaviourType = channelMetaDataMK94T2.getBehaviourType()) == null) {
                behaviourType = BehaviourType.CHAT;
            }
            U080F u080f = new U080F(cPCMembershipSMxPLer, cPCSyncStateZ3luKc, strEgsKh, iMyMyVU, strQLLw0g, strF4bPf, zFIz14cTt, strIvfTYNl, zM7KrVcu, mPCMessagePreviewEImdmIyv, arrayList, iBsO5Vo, jETQUrp, iD3penA, iCeTXybVl, strZPJpxWz, strOZ7qYn, zSgXstV, strRjljd6i, jUYRSwDm, strYxejkub, lDUI84, bArrJdF33N, zYdGaB1bU, zANB31q, zSVizei, zRrOpSI, zHOK23P5, channelMetaDataMK94T, iMTWLV, str, str2, behaviourType, mY3jREszJ2B0a.yiLiUsMh(), mY3jREszJ2B0a.jAM6dcNA(), null, null, lZDWsfFRp, mPCMessagePreviewRtsRj, mY3jREszJ2B0a.oyaOvpOs(), mY3jREszJ2B0a.rJCQt16(), mY3jREszJ2B0a.eLbhX59K(), mY3jREszJ2B0a.n84TFkA9(), mY3jREszJ2B0a.uTIfLNK0(), mY3jREszJ2B0a.c1pvtY(), mY3jREszJ2B0a.gOqrBax(), 0, 24, null);
            u080f.elpzZmY();
            return u080f;
        }

        public final U080F eLbhX59K(List users, String customType) {
            Object next;
            Intrinsics.checkNotNullParameter(users, "users");
            Intrinsics.checkNotNullParameter(customType, "customType");
            U080F u080f = new U080F(CPCMembership.CHAT, CPCSyncState.UNSYNCED, "", 2, "", "", true, "", false, null, users, users.size(), 0L, 0, 0, "{\"type\":\"P2P\",\"pay:site:1\":\"1\",\"request:site:1\":\"0\",\"channelUrlVersion\":2}", "", false, customType, 0L, "", Long.valueOf(SFMiYa.eszJ2B0a()), null, true, true, false, false, true, null, users.size(), null, null, null, true, null, null, null, null, null, null, null, null, null, null, null, null, -1073741824, 16381, null);
            if (u080f.wZvYQ() == 1) {
                u080f.eLbhX59K(CPCMembership.SELF);
            }
            Iterator it2 = users.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((VI3TfJlk) next).pv6OM());
            VI3TfJlk vI3TfJlk = (VI3TfJlk) next;
            u080f.hFmLjv(vI3TfJlk != null ? vI3TfJlk.egsKh() : null);
            u080f.eLbhX59K = u080f.nZaGFW();
            u080f.jQ1un5PA(((VI3TfJlk) u080f.oqgjooY().get(0)).eszJ2B0a() + "_" + u080f.eLbhX59K);
            u080f.ivfTYNl = u080f.m7KrVcu(u080f.myMyVU());
            u080f.nCkWf(u080f.pv6OM(u080f.myMyVU()));
            return u080f;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
        public final U080F eszJ2B0a(ChatChannelData channel) {
            List listEmptyList;
            NamingBehaviour namingBehaviourEszJ2B0a;
            Integer namingBehaviour;
            ParticipantProfile participantProfile;
            Integer channelVersion;
            Intrinsics.checkNotNullParameter(channel, "channel");
            Metadata metadata = channel.getMetadata();
            int iIntValue = (metadata == null || (channelVersion = metadata.getChannelVersion()) == null) ? 1 : channelVersion.intValue();
            CPCMembership cPCMembership = Intrinsics.areEqual(channel.getCustomType(), "p2p::group") ? CPCMembership.GROUP : CPCMembership.CHAT;
            List<String> participants = channel.getParticipants();
            if (participants != null) {
                listEmptyList = new ArrayList();
                for (String str : participants) {
                    Map<String, ParticipantProfile> participantProfiles = channel.getParticipantProfiles();
                    VI3TfJlk vI3TfJlkEszJ2B0a = (participantProfiles == null || (participantProfile = participantProfiles.get(str)) == null) ? null : VI3TfJlk.sVizei.eszJ2B0a(participantProfile);
                    if (vI3TfJlkEszJ2B0a != null) {
                        listEmptyList.add(vI3TfJlkEszJ2B0a);
                    }
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            MPCMessagePreview mPCMessagePreviewEszJ2B0a = N2.MY3jR.eszJ2B0a().eszJ2B0a().eszJ2B0a(channel.getLastMessage(), channel.getCustomType());
            Metadata metadata2 = channel.getMetadata();
            Integer channelPayStatus = metadata2 != null ? metadata2.getChannelPayStatus() : null;
            BehaviourType behaviourType = Intrinsics.areEqual(channel.getCustomType(), "p2p::group") ? BehaviourType.GROUP : BehaviourType.CHAT;
            Metadata metadata3 = channel.getMetadata();
            if (metadata3 == null || (namingBehaviour = metadata3.getNamingBehaviour()) == null) {
                namingBehaviourEszJ2B0a = NamingBehaviour.DEFAULT;
            } else {
                namingBehaviourEszJ2B0a = NamingBehaviour.INSTANCE.eszJ2B0a(Integer.valueOf(namingBehaviour.intValue()));
                if (namingBehaviourEszJ2B0a == null) {
                    namingBehaviourEszJ2B0a = NamingBehaviour.DEFAULT;
                }
            }
            NamingBehaviour namingBehaviour2 = namingBehaviourEszJ2B0a;
            ChatType.Companion companion = ChatType.INSTANCE;
            Metadata metadata4 = channel.getMetadata();
            ChatType chatTypeAXYSYCVY = companion.aXYSYCVY(metadata4 != null ? metadata4.getType() : null);
            if (chatTypeAXYSYCVY == null) {
                chatTypeAXYSYCVY = ChatType.P2P;
            }
            Metadata metadata5 = channel.getMetadata();
            String name = metadata5 != null ? metadata5.getName() : null;
            if (name == null) {
                name = "";
            }
            ChannelMetaData channelMetaData = new ChannelMetaData(chatTypeAXYSYCVY, iIntValue, cPCMembership, name, null, null, behaviourType, namingBehaviour2, false, null, null, true, channelPayStatus != null ? channelPayStatus.toString() : null, null, null, null);
            CPCSyncState cPCSyncState = CPCSyncState.SYNCED;
            String channelId = channel.getChannelId();
            if (channelId == null) {
                channelId = "NA";
            }
            String channelId2 = channel.getChannelId();
            String str2 = channelId2 == null ? "NA" : channelId2;
            Long createdAt = channel.getCreatedAt();
            int size = list.size();
            long jEszJ2B0a = SFMiYa.eszJ2B0a();
            String customType = channel.getCustomType();
            int size2 = list.size();
            Metadata metadata6 = channel.getMetadata();
            String name2 = metadata6 != null ? metadata6.getName() : null;
            String str3 = name2 == null ? "" : name2;
            Metadata metadata7 = channel.getMetadata();
            String coverUrl = metadata7 != null ? metadata7.getCoverUrl() : null;
            String str4 = coverUrl == null ? "" : coverUrl;
            BehaviourType behaviourType2 = BehaviourType.CHAT;
            Boolean boolIsVirtualChannel = channel.isVirtualChannel();
            U080F u080f = new U080F(cPCMembership, cPCSyncState, channelId, iIntValue, "", "", false, str2, false, mPCMessagePreviewEszJ2B0a, list, size, jEszJ2B0a, 0, 0, null, null, false, customType, 0L, null, createdAt, null, false, false, false, false, true, channelMetaData, size2, str3, str4, behaviourType2, true, null, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(boolIsVirtualChannel != null ? boolIsVirtualChannel.booleanValue() : false), 0, 7736, null);
            u080f.elpzZmY();
            return u080f;
        }

        public final String zDWsfFRp(int i10, List users, String customType) {
            Intrinsics.checkNotNullParameter(users, "users");
            Intrinsics.checkNotNullParameter(customType, "customType");
            U080F u080fELbhX59K = eLbhX59K(users, customType);
            u080fELbhX59K.wzitIAJ8(i10);
            return u080fELbhX59K.nZaGFW();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        OLD_NON_MIGRATED_ACCREFID(0),
        OLD_MIGRATED_ACCREFID(1),
        NEW_ACCREFID(2);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String asString;
        private final int statusCode;

        MY3jR(int i10) {
            this.statusCode = i10;
            this.asString = String.valueOf(i10);
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final String getAsString() {
            return this.asString;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MPCBaseChannel.ParticipantKeySource.values().length];
            try {
                iArr[MPCBaseChannel.ParticipantKeySource.IDENTIFIER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MPCBaseChannel.ParticipantKeySource.SENDBIRD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[CPCMembership.values().length];
            try {
                iArr2[CPCMembership.SELF.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CPCMembership.CHAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CPCMembership.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CPCMembership.GROUPP4B.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public /* synthetic */ U080F(CPCMembership cPCMembership, CPCSyncState cPCSyncState, String str, int i10, String str2, String str3, boolean z10, String str4, boolean z11, MPCMessagePreview mPCMessagePreview, List list, int i11, long j10, int i12, int i13, String str5, String str6, boolean z12, String str7, long j11, String str8, Long l10, byte[] bArr, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, ChannelMetaData channelMetaData, int i14, String str9, String str10, BehaviourType behaviourType, boolean z18, Long l11, String str11, String str12, Long l12, MPCMessagePreview mPCMessagePreview2, Long l13, Long l14, Integer num, MarkAsReadUpdateState markAsReadUpdateState, Long l15, String str13, Boolean bool, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(cPCMembership, cPCSyncState, str, i10, str2, str3, (i15 & 64) != 0 ? false : z10, str4, (i15 & 256) != 0 ? false : z11, mPCMessagePreview, list, i11, j10, i12, i13, str5, str6, z12, str7, j11, str8, l10, bArr, z13, z14, z15, z16, z17, channelMetaData, i14, (1073741824 & i15) != 0 ? "" : str9, (i15 & Integer.MIN_VALUE) != 0 ? "" : str10, (i16 & 1) != 0 ? BehaviourType.CHAT : behaviourType, z18, (i16 & 4) != 0 ? null : l11, (i16 & 8) != 0 ? null : str11, (i16 & 16) != 0 ? null : str12, (i16 & 32) != 0 ? null : l12, (i16 & 64) != 0 ? null : mPCMessagePreview2, (i16 & 128) != 0 ? null : l13, (i16 & 256) != 0 ? null : l14, (i16 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : num, (i16 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : markAsReadUpdateState, (i16 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : l15, (i16 & 4096) != 0 ? null : str13, (i16 & 8192) != 0 ? null : bool);
    }

    public static /* synthetic */ Pair asrpyB(TaggingSendbirdConfig taggingSendbirdConfig, U080F u080f, Function1 function1, Map map, String str, int i10, TaggingSendbirdConfig taggingSendbirdConfig2, int i11, Object obj) {
        if ((i11 & 64) != 0) {
            taggingSendbirdConfig2 = taggingSendbirdConfig;
        }
        return ax4dV(taggingSendbirdConfig, u080f, function1, map, str, i10, taggingSendbirdConfig2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    public static final Pair ax4dV(TaggingSendbirdConfig taggingSendbirdConfig, U080F u080f, Function1 function1, Map map, String str, int i10, TaggingSendbirdConfig taggingSendbirdConfig2) {
        String strAkPTh9t = u080f.akPTh9t(str);
        String str2 = (String) function1.invoke(str);
        if (strAkPTh9t != null && !StringsKt.isBlank(strAkPTh9t) && Bv3FS.mTWLV(strAkPTh9t)) {
            return new Pair("@" + strAkPTh9t, Boolean.FALSE);
        }
        if ((strAkPTh9t != null && !StringsKt.isBlank(strAkPTh9t)) || (str2 != null && !StringsKt.isBlank(str2))) {
            if (strAkPTh9t == null) {
                strAkPTh9t = str2;
            }
            String str3 = "@" + strAkPTh9t;
            IntRange intRange = new IntRange(i10, str3.length() + i10);
            String strYeAakhkZ = Lx1jI.yeAakhkZ(str3);
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
            map.put(intRange, new ZnYtB8l(str, str3, null, strYeAakhkZ));
            return new Pair(str3, Boolean.TRUE);
        }
        Boolean shouldCheckSbIdCharCount = taggingSendbirdConfig2.getShouldCheckSbIdCharCount();
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(shouldCheckSbIdCharCount, bool)) {
            Integer sbIdCharCount = taggingSendbirdConfig2.getSbIdCharCount();
            int length = str.length();
            if (sbIdCharCount != null && sbIdCharCount.intValue() == length) {
                if (u080f.gGesuy64()) {
                    IntRange intRange2 = new IntRange(i10, 7 + i10);
                    String strYeAakhkZ2 = Lx1jI.yeAakhkZ("@Member");
                    Intrinsics.checkNotNullExpressionValue(strYeAakhkZ2, "getNameInitials(...)");
                    map.put(intRange2, new ZnYtB8l(str, "@Member", null, strYeAakhkZ2));
                    return new Pair("@Member", Boolean.TRUE);
                }
            }
        } else if (u080f.gGesuy64()) {
            IntRange intRange3 = new IntRange(i10, 7 + i10);
            String strYeAakhkZ3 = Lx1jI.yeAakhkZ("@Member");
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ3, "getNameInitials(...)");
            map.put(intRange3, new ZnYtB8l(str, "@Member", null, strYeAakhkZ3));
            return new Pair("@Member", Boolean.TRUE);
        }
        return new Pair("@\u200b{" + str + "}", bool);
    }

    public static final boolean bJd1xA(U080F u080f) {
        VI3TfJlk vI3TfJlkGbFHS2 = u080f.gbFHS2();
        return com.paytm.android.chat.utils.U080F.rjljd6i(u080f, vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.yRhi0ouT() : null);
    }

    public static final String bYzRfh(U080F u080f) {
        return u080f.sgCXktTD();
    }

    public static final p701x2.MY3jR c1pvtY(U080F u080f) {
        return new p701x2.MY3jR(u080f);
    }

    public static final LNd998w fJF5ikJ(U080F u080f) {
        return new LNd998w(u080f);
    }

    public static /* synthetic */ Pair fk0tr(TaggingSendbirdConfig taggingSendbirdConfig, U080F u080f, Function1 function1, Map map, String str, int i10, TaggingSendbirdConfig taggingSendbirdConfig2, int i11, Object obj) {
        if ((i11 & 64) != 0) {
            taggingSendbirdConfig2 = taggingSendbirdConfig;
        }
        return gA0EO(taggingSendbirdConfig, u080f, function1, map, str, i10, taggingSendbirdConfig2);
    }

    public static final String g6RGH0(U080F u080f) {
        return u080f.rCZ0V();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    public static final Pair gA0EO(TaggingSendbirdConfig taggingSendbirdConfig, U080F u080f, Function1 function1, Map map, String str, int i10, TaggingSendbirdConfig taggingSendbirdConfig2) {
        String strAkPTh9t = u080f.akPTh9t(str);
        String str2 = (String) function1.invoke(str);
        if (strAkPTh9t != null && !StringsKt.isBlank(strAkPTh9t) && Bv3FS.mTWLV(strAkPTh9t)) {
            return new Pair("@" + strAkPTh9t, Boolean.FALSE);
        }
        if ((strAkPTh9t != null && !StringsKt.isBlank(strAkPTh9t)) || (str2 != null && !StringsKt.isBlank(str2))) {
            if (strAkPTh9t == null) {
                strAkPTh9t = str2;
            }
            String str3 = "@" + strAkPTh9t;
            IntRange intRange = new IntRange(i10, str3.length() + i10);
            String strYeAakhkZ = Lx1jI.yeAakhkZ(str3);
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
            map.put(intRange, new ZnYtB8l(str, str3, null, strYeAakhkZ));
            return new Pair(str3, Boolean.TRUE);
        }
        Boolean shouldCheckSbIdCharCount = taggingSendbirdConfig2.getShouldCheckSbIdCharCount();
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(shouldCheckSbIdCharCount, bool)) {
            Integer sbIdCharCount = taggingSendbirdConfig2.getSbIdCharCount();
            int length = str.length();
            if (sbIdCharCount != null && sbIdCharCount.intValue() == length) {
                if (u080f.gGesuy64()) {
                    IntRange intRange2 = new IntRange(i10, 7 + i10);
                    String strYeAakhkZ2 = Lx1jI.yeAakhkZ("@Member");
                    Intrinsics.checkNotNullExpressionValue(strYeAakhkZ2, "getNameInitials(...)");
                    map.put(intRange2, new ZnYtB8l(str, "@Member", null, strYeAakhkZ2));
                    return new Pair("@Member", Boolean.TRUE);
                }
            }
        } else if (u080f.gGesuy64()) {
            IntRange intRange3 = new IntRange(i10, 7 + i10);
            String strYeAakhkZ3 = Lx1jI.yeAakhkZ("@Member");
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ3, "getNameInitials(...)");
            map.put(intRange3, new ZnYtB8l(str, "@Member", null, strYeAakhkZ3));
            return new Pair("@Member", Boolean.TRUE);
        }
        return new Pair("@\u200b{" + str + "}", bool);
    }

    public static /* synthetic */ C2.RFQ3AA8 jdF33N(U080F u080f, String str, TaggingSendbirdConfig taggingSendbirdConfig, Function1 function1, Map map, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            map = new LinkedHashMap();
        }
        return u080f.wtGiK9b(str, taggingSendbirdConfig, function1, map);
    }

    public static final String k1RnCK1W(TaggingSendbirdConfig taggingSendbirdConfig, U080F u080f, Function1 function1, Map map, String sbId, int i10) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        return (String) asrpyB(taggingSendbirdConfig, u080f, function1, map, sbId, i10, null, 64, null).getFirst();
    }

    public static final boolean o2Yc6s8(U080F u080f) {
        return com.paytm.android.chat.utils.U080F.oZ7qYn(u080f);
    }

    public static final Pair pIeOLUO0(TaggingSendbirdConfig taggingSendbirdConfig, U080F u080f, Function1 function1, Map map, String sbId, int i10) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        return asrpyB(taggingSendbirdConfig, u080f, function1, map, sbId, i10, null, 64, null);
    }

    public static final Map pwNLHN6(U080F u080f) {
        return u080f.dhljW();
    }

    public static final String sxIF4R1(U080F u080f) {
        return u080f.ajI4U();
    }

    public static final Integer tV9jQB5(U080F u080f) {
        VI3TfJlk vI3TfJlkGbFHS2 = u080f.gbFHS2();
        String strOsx7Pl0E = com.paytm.android.chat.utils.U080F.osx7Pl0E(vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.yRhi0ouT() : null);
        if (strOsx7Pl0E != null) {
            return StringsKt.toIntOrNull(strOsx7Pl0E);
        }
        return null;
    }

    public static final String u4hrVG5i(U080F u080f, String id2, int i10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        String strGA0EO = Bv3FS.gA0EO(GU39Hcg.eszJ2B0a.dUI84(u080f.oG3PNj().oZ7qYn(id2)));
        if (strGA0EO == null) {
            return Intrinsics.areEqual(N2.MY3jR.eszJ2B0a().mK94T().getUserId(), id2) ? "You" : "Member";
        }
        return strGA0EO;
    }

    public static final PayButtonView.Type xAepMXB(U080F u080f) {
        return com.paytm.android.chat.utils.U080F.ivfTYNl(u080f);
    }

    public static final Pair z3luKc(TaggingSendbirdConfig taggingSendbirdConfig, U080F u080f, Function1 function1, Map map, String sbId, int i10) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        return fk0tr(taggingSendbirdConfig, u080f, function1, map, sbId, i10, null, 64, null);
    }

    public static /* synthetic */ SpannableString zgyCN88q(U080F u080f, String str, TaggingSendbirdConfig taggingSendbirdConfig, Function1 function1, Map map, Function2 function2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            map = new LinkedHashMap();
        }
        return u080f.pGHyP(str, taggingSendbirdConfig, function1, map, function2);
    }

    public final String aB0u11() {
        return (String) this.akPTh9t.getValue();
    }

    public final String aNB31q() {
        return this.rJCQt16;
    }

    public final String ajI4U() {
        if (Intrinsics.areEqual(this.rtsRj, "p2c::self_transfer")) {
            String strAkPTh9t = N2.MY3jR.eszJ2B0a().eImdmIyv().akPTh9t();
            if (!StringsKt.isBlank(strAkPTh9t)) {
                return strAkPTh9t;
            }
        }
        if (gGesuy64()) {
            return egsKh().zDWsfFRp();
        }
        String strELbhX59K = x2.AAnYcst.MY3jR.eLbhX59K(oG3PNj(), null, 1, null);
        return strELbhX59K == null ? "" : strELbhX59K;
    }

    public final String akPTh9t(String sendbirdId) {
        Intrinsics.checkNotNullParameter(sendbirdId, "sendbirdId");
        String strGA0EO = Bv3FS.gA0EO(oG3PNj().oZ7qYn(sendbirdId));
        if (strGA0EO != null) {
            return strGA0EO;
        }
        if (Intrinsics.areEqual(N2.MY3jR.eszJ2B0a().mK94T().getUserId(), sendbirdId)) {
            return "You";
        }
        return null;
    }

    public final long baBvqf() {
        return this.uTIfLNK0;
    }

    public String bsO5Vo() {
        Object objName;
        CPCMembership cPCMembershipEszJ2B0a = eszJ2B0a();
        if (cPCMembershipEszJ2B0a == null || (objName = cPCMembershipEszJ2B0a.name()) == null) {
            objName = CPCMembership.CHAT;
        }
        String strValueOf = String.valueOf(objName);
        List list = this.qLLw0g;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String strEszJ2B0a = ((VI3TfJlk) it2.next()).eszJ2B0a();
            if (strEszJ2B0a != null) {
                arrayList.add(strEszJ2B0a);
            }
        }
        return eTQUrp(strValueOf, arrayList);
    }

    public final Long bzHsCEa() {
        return this.ydGaB1bU;
    }

    public final String cNOKsX(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return GU39Hcg.rJCQt16(input, null, new Function2() { // from class: w2.N1vNRFSd
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return U080F.u4hrVG5i(this.njNibPNp, (String) obj, ((Integer) obj2).intValue());
            }
        }, 2, null);
    }

    public final boolean cSo0B() {
        return ((Boolean) this.bzHsCEa.getValue()).booleanValue();
    }

    public final p217h2.GU39Hcg ceTXybVl() {
        ChatType chatType;
        p217h2.GU39Hcg gU39Hcg = new p217h2.GU39Hcg(null, null, 3, null);
        ChannelMetaData channelMetaData = this.wtGiK9b;
        if (channelMetaData == null || (chatType = channelMetaData.getChatType()) == null) {
            chatType = ChatType.P2P;
        }
        gU39Hcg.aXYSYCVY(chatType);
        return gU39Hcg;
    }

    public final Integer cn2fu() {
        return (Integer) this.kOOHmYh.getValue();
    }

    public final Long d3penA() {
        return this.myMyVU;
    }

    public final Map dhljW() {
        HashMap map = new HashMap();
        List<VI3TfJlk> listOFBLnx7 = oFBLnx7();
        if (listOFBLnx7 != null) {
            for (VI3TfJlk vI3TfJlk : listOFBLnx7) {
                p643v2.MY3jR mY3jRYdGaB1bU = vI3TfJlk.ydGaB1bU();
                String strAXYSYCVY = vI3TfJlk.aXYSYCVY();
                if (strAXYSYCVY == null) {
                    strAXYSYCVY = "";
                }
                map.put(strAXYSYCVY, vI3TfJlk.ax4dV(this, mY3jRYdGaB1bU));
            }
        }
        return map;
    }

    public final void e0iijGfH(U080F newChannel, boolean z10) {
        Long updatedAt;
        Long updatedAt2;
        Intrinsics.checkNotNullParameter(newChannel, "newChannel");
        this.zDWsfFRp = newChannel.zDWsfFRp;
        eLbhX59K(newChannel.eszJ2B0a());
        this.sMxPLer = newChannel.sMxPLer;
        this.bsO5Vo = newChannel.bsO5Vo;
        this.wtGiK9b = newChannel.wtGiK9b;
        this.q1ORKN = newChannel.q1ORKN;
        this.uTIfLNK0 = newChannel.uTIfLNK0;
        this.uYRSwDm = newChannel.uYRSwDm;
        this.yxejkub = newChannel.yxejkub;
        this.mTWLV = newChannel.mTWLV;
        this.rJCQt16 = newChannel.rJCQt16;
        this.jAM6dcNA = newChannel.jAM6dcNA;
        this.rtsRj = newChannel.rtsRj;
        this.oyaOvpOs = newChannel.oyaOvpOs;
        this.n84TFkA9 = newChannel.n84TFkA9;
        this.c1pvtY = newChannel.c1pvtY;
        this.eImdmIyv = newChannel.eImdmIyv;
        this.mK94T = newChannel.mK94T;
        this.eTQUrp = newChannel.eTQUrp;
        this.nyeBEo = newChannel.nyeBEo;
        this.jdF33N = newChannel.jdF33N;
        this.egsKh = newChannel.egsKh;
        Integer num = newChannel.fIz14cTt;
        if (num != null) {
            this.fIz14cTt = num;
        }
        Long l10 = newChannel.m7KrVcu;
        if (l10 != null) {
            this.m7KrVcu = l10;
        }
        String str = newChannel.rrOpSI;
        if (str != null) {
            this.rrOpSI = str;
        }
        MPCMessagePreview mPCMessagePreview = this.zPJpxWz;
        long jLongValue = -1;
        long msgPreviewTimeStamp = mPCMessagePreview != null ? mPCMessagePreview.getMsgPreviewTimeStamp() : -1L;
        MPCMessagePreview mPCMessagePreview2 = newChannel.zPJpxWz;
        long msgPreviewTimeStamp2 = mPCMessagePreview2 != null ? mPCMessagePreview2.getMsgPreviewTimeStamp() : -1L;
        MPCMessagePreview mPCMessagePreview3 = this.zPJpxWz;
        long jLongValue2 = (mPCMessagePreview3 == null || (updatedAt2 = mPCMessagePreview3.getUpdatedAt()) == null) ? -1L : updatedAt2.longValue();
        MPCMessagePreview mPCMessagePreview4 = newChannel.zPJpxWz;
        if (mPCMessagePreview4 != null && (updatedAt = mPCMessagePreview4.getUpdatedAt()) != null) {
            jLongValue = updatedAt.longValue();
        }
        if (msgPreviewTimeStamp <= msgPreviewTimeStamp2 || jLongValue2 <= jLongValue || z10) {
            this.zPJpxWz = newChannel.zPJpxWz;
        }
        MPCMessagePreview mPCMessagePreview5 = this.sgXstV;
        if (mPCMessagePreview5 != null) {
            mPCMessagePreview5.getMsgPreviewTimeStamp();
        }
        MPCMessagePreview mPCMessagePreview6 = newChannel.sgXstV;
        if (mPCMessagePreview6 != null) {
            mPCMessagePreview6.getMsgPreviewTimeStamp();
        }
        if (msgPreviewTimeStamp <= msgPreviewTimeStamp2) {
            this.sgXstV = newChannel.sgXstV;
        }
        Long l11 = this.ydGaB1bU;
        long jLongValue3 = l11 != null ? l11.longValue() : 0L;
        Long l12 = newChannel.ydGaB1bU;
        if (jLongValue3 < (l12 != null ? l12.longValue() : 0L)) {
            this.ydGaB1bU = newChannel.ydGaB1bU;
        }
        Long l13 = this.aNB31q;
        long jLongValue4 = l13 != null ? l13.longValue() : 0L;
        Long l14 = newChannel.aNB31q;
        if (jLongValue4 < (l14 != null ? l14.longValue() : 0L)) {
            this.aNB31q = newChannel.aNB31q;
        }
        this.oZ7qYn = newChannel.oZ7qYn;
        zDWsfFRp(newChannel.aXYSYCVY());
        this.dUI84 = newChannel.dUI84;
        this.gA0EO = newChannel.gA0EO;
        this.fk0tr = newChannel.fk0tr;
        this.z3luKc = newChannel.z3luKc;
        Long l15 = newChannel.ceTXybVl;
        if (l15 != null) {
            this.ceTXybVl = l15;
        }
        Boolean bool = newChannel.hOK23P5;
        if (bool != null) {
            this.hOK23P5 = bool;
        }
        elpzZmY();
    }

    public final String e13FQ6() {
        return (String) this.oqgjooY.getValue();
    }

    public MPCBaseChannel.ParticipantKeySource eImdmIyv() {
        for (VI3TfJlk vI3TfJlk : this.qLLw0g) {
            String strEszJ2B0a = vI3TfJlk.eszJ2B0a();
            if (strEszJ2B0a == null || strEszJ2B0a.length() == 0 || StringsKt.equals$default(vI3TfJlk.eszJ2B0a(), "NOT_SET", false, 2, null)) {
                String strZDWsfFRp = vI3TfJlk.zDWsfFRp();
                if (strZDWsfFRp == null || strZDWsfFRp.length() == 0 || StringsKt.equals$default(vI3TfJlk.zDWsfFRp(), "NOT_SET", false, 2, null)) {
                    return MPCBaseChannel.ParticipantKeySource.SENDBIRD;
                }
            }
        }
        return MPCBaseChannel.ParticipantKeySource.IDENTIFIER;
    }

    public final String eTQUrp(String str, List list) {
        String lowerCase = (str + "_" + CollectionsKt.joinToString$default(CollectionsKt.sorted(list), "_", null, null, 0, null, null, 62, null)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final p701x2.MY3jR egsKh() {
        return (p701x2.MY3jR) this.gOqrBax.getValue();
    }

    public void elpzZmY() {
        int i10 = this.zDWsfFRp;
        if (i10 == 1) {
            this.eLbhX59K = nZaGFW();
            this.ivfTYNl = "";
            this.osx7Pl0E = "";
        } else {
            if (i10 != 2) {
                return;
            }
            this.eLbhX59K = nZaGFW();
            this.ivfTYNl = m7KrVcu(this.oZ7qYn);
            this.osx7Pl0E = pv6OM(this.oZ7qYn);
        }
    }

    public final String f4bPf() {
        return this.f4bPf;
    }

    public final p582t2.MY3jR fDw2PHn() {
        elpzZmY();
        String strNZaGFW = nZaGFW();
        String str = this.oZ7qYn;
        String str2 = this.gA0EO;
        String str3 = this.fk0tr;
        CPCSyncState cPCSyncStateAXYSYCVY = aXYSYCVY();
        CPCMembership cPCMembershipEszJ2B0a = eszJ2B0a();
        int i10 = this.zDWsfFRp;
        String str4 = this.osx7Pl0E;
        String str5 = this.ivfTYNl;
        Long l10 = this.bsO5Vo;
        byte[] bArr = this.sMxPLer;
        int i11 = this.q1ORKN;
        long j10 = this.uTIfLNK0;
        int i12 = this.uYRSwDm;
        int i13 = this.yxejkub;
        String str6 = this.mTWLV;
        boolean z10 = this.rjljd6i;
        Long l11 = this.myMyVU;
        return new p582t2.MY3jR(strNZaGFW, str, cPCSyncStateAXYSYCVY, i10, cPCMembershipEszJ2B0a, str5, str4, false, str2, str3, l10, z10, null, bArr, this.zPJpxWz, this.sgXstV, i11, j10, i12, i13, str6, this.rJCQt16, this.jAM6dcNA, this.rtsRj, this.oyaOvpOs, this.n84TFkA9, this.c1pvtY, this.eImdmIyv, this.mK94T, this.eTQUrp, this.nyeBEo, this.jdF33N, this.wtGiK9b, false, false, false, this.egsKh, this.ceTXybVl, l11, this.ydGaB1bU, this.aNB31q, !gGesuy64() ? this.fIz14cTt : null, this.sVizei, this.m7KrVcu, this.rrOpSI, this.hOK23P5, 4096, 14, null);
    }

    public final String fIz14cTt() {
        return this.rtsRj;
    }

    public final boolean gGesuy64() {
        return Intrinsics.areEqual("p2p::group", this.rtsRj);
    }

    public final MPCMessagePreview gOqrBax() {
        return this.sgXstV;
    }

    public final VI3TfJlk gbFHS2() {
        Object obj = null;
        if (this.qLLw0g.isEmpty()) {
            return null;
        }
        for (Object obj2 : this.qLLw0g) {
            if (!((VI3TfJlk) obj2).pv6OM()) {
                obj = obj2;
                break;
            }
        }
        return (VI3TfJlk) obj;
    }

    public final p613u2.MY3jR h50zL1N(p613u2.MY3jR unsyncedDBChannelEntry) {
        Intrinsics.checkNotNullParameter(unsyncedDBChannelEntry, "unsyncedDBChannelEntry");
        p582t2.MY3jR mY3jREszJ2B0a = unsyncedDBChannelEntry.eszJ2B0a();
        CPCSyncState cPCSyncStateAXYSYCVY = aXYSYCVY();
        int i10 = this.zDWsfFRp;
        String str = this.ivfTYNl;
        String str2 = this.osx7Pl0E;
        CPCMembership cPCMembershipEszJ2B0a = eszJ2B0a();
        String str3 = this.eLbhX59K;
        String str4 = this.oZ7qYn;
        boolean z10 = this.rjljd6i;
        p582t2.MY3jR mY3jRAXYSYCVY = p582t2.MY3jR.aXYSYCVY(mY3jREszJ2B0a, str3, str4, cPCSyncStateAXYSYCVY, i10, cPCMembershipEszJ2B0a, str, str2, false, this.gA0EO, null, this.bsO5Vo, z10, null, this.sMxPLer, this.zPJpxWz, this.sgXstV, this.q1ORKN, this.uTIfLNK0, this.uYRSwDm, this.yxejkub, this.mTWLV, this.rJCQt16, this.jAM6dcNA, this.rtsRj, this.oyaOvpOs, this.n84TFkA9, this.c1pvtY, this.eImdmIyv, this.mK94T, this.eTQUrp, this.nyeBEo, this.jdF33N, this.wtGiK9b, false, false, false, false, this.ceTXybVl, null, null, null, null, null, null, null, null, 4608, 16350, null);
        List list = this.qLLw0g;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((VI3TfJlk) it2.next()).h50zL1N());
        }
        return new p613u2.MY3jR(mY3jRAXYSYCVY, arrayList);
    }

    public final void hFmLjv(Integer num) {
        this.fIz14cTt = num;
    }

    public final Long hOK23P5() {
        return this.aNB31q;
    }

    public final Map htsFy() {
        return (Map) this.wZvYQ.getValue();
    }

    public final String iQPti() {
        return (String) this.htsFy.getValue();
    }

    public final void ixFdeR(String str) {
        this.d3penA = str;
    }

    public final MarkAsReadUpdateState jNLC3lHE() {
        return this.sVizei;
    }

    public final void jQ1un5PA(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.oZ7qYn = str;
    }

    public final boolean jwHWK() {
        return this.rjljd6i;
    }

    public final void k85yoboL(MPCMessagePreview mPCMessagePreview) {
        this.zPJpxWz = mPCMessagePreview;
    }

    public final VI3TfJlk kOOHmYh() {
        Object obj = null;
        if (this.qLLw0g.isEmpty()) {
            return null;
        }
        for (Object obj2 : this.qLLw0g) {
            if (((VI3TfJlk) obj2).pv6OM()) {
                obj = obj2;
                break;
            }
        }
        return (VI3TfJlk) obj;
    }

    public String m7KrVcu(String channelUrl) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return StringsKt.contains$default((CharSequence) channelUrl, (CharSequence) "_", false, 2, (Object) null) ? (String) StringsKt.split$default((CharSequence) channelUrl, new String[]{"_"}, false, 0, 6, (Object) null).get(1) : "";
    }

    public final String mK94T(String str, List list) {
        return AppUtilKt.nyeBEo(eTQUrp(str, list));
    }

    public final String myMyVU() {
        return this.oZ7qYn;
    }

    public final void nCkWf(String str) {
        this.osx7Pl0E = str;
    }

    public String nZaGFW() {
        String strMK94T;
        Object objName;
        Object objName2;
        if (this.zDWsfFRp != 1) {
            if (eszJ2B0a() == CPCMembership.GROUP) {
                return this.oZ7qYn;
            }
            if (p492q2.AAnYcst.aXYSYCVY(p492q2.AAnYcst.eszJ2B0a(this.oZ7qYn)) != null) {
                return m7KrVcu(this.oZ7qYn);
            }
            CPCMembership cPCMembershipEszJ2B0a = eszJ2B0a();
            int i10 = cPCMembershipEszJ2B0a == null ? -1 : RFQ3AA8.aXYSYCVY[cPCMembershipEszJ2B0a.ordinal()];
            if (i10 == -1) {
                return this.oZ7qYn;
            }
            if (i10 == 1) {
                return AppUtilKt.nyeBEo(sMxPLer());
            }
            if (i10 == 2) {
                return AppUtilKt.nyeBEo(bsO5Vo());
            }
            if (i10 == 3) {
                return this.oZ7qYn;
            }
            if (i10 == 4) {
                return this.oZ7qYn;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (this.q1ORKN == 2) {
            int i11 = RFQ3AA8.eszJ2B0a[eImdmIyv().ordinal()];
            if (i11 == 1) {
                CPCMembership cPCMembershipEszJ2B0a2 = eszJ2B0a();
                if (cPCMembershipEszJ2B0a2 == null || (objName = cPCMembershipEszJ2B0a2.name()) == null) {
                    objName = CPCMembership.CHAT;
                }
                String strValueOf = String.valueOf(objName);
                List list = this.qLLw0g;
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String strEszJ2B0a = ((VI3TfJlk) it2.next()).eszJ2B0a();
                    if (strEszJ2B0a != null) {
                        arrayList.add(strEszJ2B0a);
                    }
                }
                strMK94T = mK94T(strValueOf, arrayList);
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                CPCMembership cPCMembershipEszJ2B0a3 = eszJ2B0a();
                if (cPCMembershipEszJ2B0a3 == null || (objName2 = cPCMembershipEszJ2B0a3.name()) == null) {
                    objName2 = CPCMembership.CHAT;
                }
                String strValueOf2 = String.valueOf(objName2);
                List list2 = this.qLLw0g;
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    String strAXYSYCVY = ((VI3TfJlk) it3.next()).aXYSYCVY();
                    if (strAXYSYCVY != null) {
                        arrayList2.add(strAXYSYCVY);
                    }
                }
                strMK94T = mK94T(strValueOf2, arrayList2);
            }
        } else {
            strMK94T = "";
        }
        return this.q1ORKN > 2 ? this.oZ7qYn : strMK94T;
    }

    public final Integer nyeBEo() {
        return this.fIz14cTt;
    }

    public final List oFBLnx7() {
        if (this.qLLw0g.isEmpty()) {
            return null;
        }
        List list = this.qLLw0g;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((VI3TfJlk) obj).pv6OM()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final LNd998w oG3PNj() {
        return (LNd998w) this.yiLiUsMh.getValue();
    }

    public final boolean oZuW0() {
        return aXYSYCVY() == CPCSyncState.SYNCED;
    }

    public final List oqgjooY() {
        return this.qLLw0g;
    }

    public final SpannableString pGHyP(String templateText, final TaggingSendbirdConfig sbIdCharCountConfig, final Function1 fallbackMentionText, final Map listToAddMember, Function2 function2) {
        Intrinsics.checkNotNullParameter(templateText, "templateText");
        Intrinsics.checkNotNullParameter(sbIdCharCountConfig, "sbIdCharCountConfig");
        Intrinsics.checkNotNullParameter(fallbackMentionText, "fallbackMentionText");
        Intrinsics.checkNotNullParameter(listToAddMember, "listToAddMember");
        if (function2 != null) {
            return AppUtilKt.jdF33N(templateText, new Function2() { // from class: w2.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return U080F.pIeOLUO0(sbIdCharCountConfig, this, fallbackMentionText, listToAddMember, (String) obj, ((Integer) obj2).intValue());
                }
            }, function2);
        }
        SpannableString spannableStringValueOf = SpannableString.valueOf(GU39Hcg.yxejkub(templateText, "@\\{(\\d+)\\}", new Function2() { // from class: w2.RFQ3AA8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return U080F.k1RnCK1W(sbIdCharCountConfig, this, fallbackMentionText, listToAddMember, (String) obj, ((Integer) obj2).intValue());
            }
        }));
        Intrinsics.checkNotNull(spannableStringValueOf);
        return spannableStringValueOf;
    }

    public final ChannelMetaData pXVfQS() {
        return this.wtGiK9b;
    }

    public final boolean pfHToxF() {
        return ((Boolean) this.dhljW.getValue()).booleanValue();
    }

    public final void pjLCAo(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.qLLw0g = list;
    }

    public String pv6OM(String channelUrl) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        return StringsKt.contains$default((CharSequence) channelUrl, (CharSequence) "_", false, 2, (Object) null) ? (String) StringsKt.split$default((CharSequence) channelUrl, new String[]{"_"}, false, 0, 6, (Object) null).get(0) : "";
    }

    public final String qCP0O() {
        return this.d3penA;
    }

    public final boolean r5PETn() {
        return this.nyeBEo;
    }

    public final String rCZ0V() {
        String strDUI84 = x2.AAnYcst.MY3jR.dUI84(oG3PNj(), null, 1, null);
        return strDUI84 == null ? "" : strDUI84;
    }

    public final Boolean rD35B() {
        return this.hOK23P5;
    }

    public final int rE2D9ww() {
        return this.uYRSwDm;
    }

    public final Long rrOpSI() {
        return this.m7KrVcu;
    }

    public final void rxiMtKDl(String str) {
        this.f4bPf = str;
    }

    public String sMxPLer() {
        CPCMembership cPCMembershipEszJ2B0a = eszJ2B0a();
        String strName = cPCMembershipEszJ2B0a != null ? cPCMembershipEszJ2B0a.name() : null;
        String lowerCase = (strName + "_" + ((VI3TfJlk) this.qLLw0g.get(0)).eszJ2B0a()).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final String sVizei() {
        Object objName;
        String strName;
        if (this.zDWsfFRp == 2) {
            List listSplit$default = StringsKt.split$default((CharSequence) this.oZ7qYn, new String[]{"_"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                return (String) CollectionsKt.last(listSplit$default);
            }
            CPCMembership cPCMembershipEszJ2B0a = eszJ2B0a();
            if (cPCMembershipEszJ2B0a == null || (strName = cPCMembershipEszJ2B0a.name()) == null) {
                strName = "membershipType";
            }
            return strName + "_" + this.oZ7qYn;
        }
        CPCMembership cPCMembershipEszJ2B0a2 = eszJ2B0a();
        if (cPCMembershipEszJ2B0a2 == null || (objName = cPCMembershipEszJ2B0a2.name()) == null) {
            objName = CPCMembership.CHAT;
        }
        String strValueOf = String.valueOf(objName);
        List list = this.qLLw0g;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String strEszJ2B0a = ((VI3TfJlk) it2.next()).eszJ2B0a();
            if (strEszJ2B0a != null) {
                arrayList.add(strEszJ2B0a);
            }
        }
        return mK94T(strValueOf, arrayList);
    }

    public final String sgCXktTD() {
        if (gGesuy64()) {
            return egsKh().ivfTYNl();
        }
        String strZDWsfFRp = x2.AAnYcst.MY3jR.zDWsfFRp(oG3PNj(), null, 1, null);
        return strZDWsfFRp == null ? "" : strZDWsfFRp;
    }

    public final String sgXstV() {
        return this.fk0tr;
    }

    public final PayButtonView.Type supclA() {
        return (PayButtonView.Type) this.jNLC3lHE.getValue();
    }

    public final int wZvYQ() {
        return this.q1ORKN;
    }

    public final C2.RFQ3AA8 wtGiK9b(String templateText, final TaggingSendbirdConfig sbIdCharCountConfig, final Function1 fallbackMentionText, final Map listToAddMember) {
        Intrinsics.checkNotNullParameter(templateText, "templateText");
        Intrinsics.checkNotNullParameter(sbIdCharCountConfig, "sbIdCharCountConfig");
        Intrinsics.checkNotNullParameter(fallbackMentionText, "fallbackMentionText");
        Intrinsics.checkNotNullParameter(listToAddMember, "listToAddMember");
        return AppUtilKt.yxejkub(templateText, new Function2() { // from class: w2.AAnYcst
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return U080F.z3luKc(sbIdCharCountConfig, this, fallbackMentionText, listToAddMember, (String) obj, ((Integer) obj2).intValue());
            }
        });
    }

    public final void wzitIAJ8(int i10) {
        this.zDWsfFRp = i10;
    }

    public final TPlO3 yRhi0ouT() {
        VI3TfJlk vI3TfJlkKOOHmYh = kOOHmYh();
        p643v2.MY3jR mY3jRYdGaB1bU = vI3TfJlkKOOHmYh != null ? vI3TfJlkKOOHmYh.ydGaB1bU() : null;
        if (vI3TfJlkKOOHmYh != null) {
            return vI3TfJlkKOOHmYh.ax4dV(this, mY3jRYdGaB1bU);
        }
        return null;
    }

    public final Long ydGaB1bU() {
        return this.bsO5Vo;
    }

    public final void yeAakhkZ(int i10) {
        this.uYRSwDm = i10;
    }

    public final MPCMessagePreview yiLiUsMh() {
        return this.zPJpxWz;
    }

    public final String zlPyDfl() {
        return this.gA0EO;
    }

    public U080F(CPCMembership cPCMembership, CPCSyncState cPCSyncState, String str, int i10, String str2, String str3, boolean z10, String str4, boolean z11, MPCMessagePreview mPCMessagePreview, List list, int i11, long j10, int i12, int i13, String str5, String str6, boolean z12, String str7, long j11, String str8, Long l10, byte[] bArr, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, ChannelMetaData channelMetaData, int i14, String str9, String str10, BehaviourType behaviourType, boolean z18, Long l11, String str11, String str12, Long l12, MPCMessagePreview mPCMessagePreview2, Long l13, Long l14, Integer num, MarkAsReadUpdateState markAsReadUpdateState, Long l15, String str13, Boolean bool) {
        super(cPCSyncState, cPCMembership);
        this.eLbhX59K = str;
        this.zDWsfFRp = i10;
        this.ivfTYNl = str2;
        this.osx7Pl0E = str3;
        this.dUI84 = z10;
        this.oZ7qYn = str4;
        this.rjljd6i = z11;
        this.zPJpxWz = mPCMessagePreview;
        this.qLLw0g = list;
        this.q1ORKN = i11;
        this.uTIfLNK0 = j10;
        this.uYRSwDm = i12;
        this.yxejkub = i13;
        this.mTWLV = str5;
        this.rJCQt16 = str6;
        this.jAM6dcNA = z12;
        this.rtsRj = str7;
        this.oyaOvpOs = j11;
        this.n84TFkA9 = str8;
        this.bsO5Vo = l10;
        this.sMxPLer = bArr;
        this.c1pvtY = z13;
        this.eImdmIyv = z14;
        this.mK94T = z15;
        this.eTQUrp = z16;
        this.nyeBEo = z17;
        this.wtGiK9b = channelMetaData;
        this.jdF33N = i14;
        this.gA0EO = str9;
        this.fk0tr = str10;
        this.z3luKc = behaviourType;
        this.egsKh = z18;
        this.ceTXybVl = l11;
        this.d3penA = str11;
        this.f4bPf = str12;
        this.myMyVU = l12;
        this.sgXstV = mPCMessagePreview2;
        this.ydGaB1bU = l13;
        this.aNB31q = l14;
        this.fIz14cTt = num;
        this.sVizei = markAsReadUpdateState;
        this.m7KrVcu = l15;
        this.rrOpSI = str13;
        this.hOK23P5 = bool;
        this.yiLiUsMh = LazyKt.lazy(new Function0() { // from class: w2.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.fJF5ikJ(this.njNibPNp);
            }
        });
        this.gOqrBax = LazyKt.lazy(new Function0() { // from class: w2.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.c1pvtY(this.njNibPNp);
            }
        });
        this.bzHsCEa = LazyKt.lazy(new Function0() { // from class: w2.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(U080F.bJd1xA(this.njNibPNp));
            }
        });
        this.jNLC3lHE = LazyKt.lazy(new Function0() { // from class: w2.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.xAepMXB(this.njNibPNp);
            }
        });
        this.kOOHmYh = LazyKt.lazy(new Function0() { // from class: w2.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.tV9jQB5(this.njNibPNp);
            }
        });
        this.wZvYQ = LazyKt.lazy(new Function0() { // from class: w2.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.pwNLHN6(this.njNibPNp);
            }
        });
        this.akPTh9t = LazyKt.lazy(new Function0() { // from class: w2.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.bYzRfh(this.njNibPNp);
            }
        });
        this.oqgjooY = LazyKt.lazy(new Function0() { // from class: w2.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.sxIF4R1(this.njNibPNp);
            }
        });
        this.htsFy = LazyKt.lazy(new Function0() { // from class: w2.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return U080F.g6RGH0(this.njNibPNp);
            }
        });
        this.dhljW = LazyKt.lazy(new Function0() { // from class: w2.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(U080F.o2Yc6s8(this.njNibPNp));
            }
        });
    }
}
