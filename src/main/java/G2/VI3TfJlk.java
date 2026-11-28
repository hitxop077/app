package G2;

import V2.ParticipantProfile;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.bean.RegistrationStatus;
import com.paytm.android.chat.bean.UserMetaData;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.data.db.room.entry.DBUserEntry;
import com.paytm.android.chat.data.models.UserRole;
import com.paytm.android.chat.data.models.channels.membersdata.ChannelMemberState;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.data.models.sync.base.MPCSyncInfo;
import com.paytm.android.chat.data.models.sync.user.MPCUserSyncStatus;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p217h2.Db8eU7XV;
import p217h2.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk extends H2.MY3jR {
    public final boolean aNB31q;
    public String bsO5Vo;
    public String c1pvtY;
    public String ceTXybVl;
    public String d3penA;
    public MPCUserSyncStatus dUI84;
    public UserMetaData eImdmIyv;
    public DBUserEntry.ChatPaymentMetadata eTQUrp;
    public Long egsKh;
    public String f4bPf;
    public com.paytm.android.chat.bean.jsonbean.U080F fIz14cTt;
    public final UserRole fk0tr;
    public String gA0EO;
    public boolean ivfTYNl;
    public boolean jAM6dcNA;
    public Boolean jdF33N;
    public String mK94T;
    public String mTWLV;
    public Integer myMyVU;
    public byte[] n84TFkA9;
    public com.paytm.android.chat.contact.XbU7b nyeBEo;
    public String oZ7qYn;
    public MPCSyncInfo osx7Pl0E;
    public boolean oyaOvpOs;
    public DBUserEntry.PrimaryBankNameModel q1ORKN;
    public DBUserEntry.VerifiedNameModel qLLw0g;
    public String rJCQt16;
    public String rjljd6i;
    public boolean rtsRj;
    public String sMxPLer;
    public ChannelMemberState sgXstV;
    public String uTIfLNK0;
    public String uYRSwDm;
    public Boolean wtGiK9b;
    public final Long ydGaB1bU;
    public Boolean yxejkub;
    public p643v2.MY3jR z3luKc;
    public String zPJpxWz;
    public static final MY3jR sVizei = new MY3jR(null);
    public static final int m7KrVcu = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        NOT_AVAILABLE,
        NOT_EXPIRED,
        EXPIRED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk aXYSYCVY(DBUserEntry databaseEntry) {
            Intrinsics.checkNotNullParameter(databaseEntry, "databaseEntry");
            CPCSyncState cPCSyncStateZ3luKc = databaseEntry.z3luKc();
            boolean zM7KrVcu = databaseEntry.m7KrVcu();
            String strN84TFkA9 = databaseEntry.n84TFkA9();
            String strBsO5Vo = databaseEntry.bsO5Vo();
            DBUserEntry.VerifiedNameModel verifiedNameModelYdGaB1bU = databaseEntry.ydGaB1bU();
            DBUserEntry.PrimaryBankNameModel primaryBankNameModelETQUrp = databaseEntry.eTQUrp();
            MPCSyncInfo mPCSyncInfoJAM6dcNA = databaseEntry.jAM6dcNA();
            MPCUserSyncStatus mPCUserSyncStatusEgsKh = databaseEntry.egsKh();
            String strWtGiK9b = databaseEntry.wtGiK9b();
            String strJdF33N = databaseEntry.jdF33N();
            String strIvfTYNl = databaseEntry.ivfTYNl();
            String strRJCQt16 = databaseEntry.rJCQt16();
            Boolean boolANB31q = databaseEntry.aNB31q();
            String strYxejkub = databaseEntry.yxejkub();
            String strUYRSwDm = databaseEntry.uYRSwDm();
            boolean zRrOpSI = databaseEntry.rrOpSI();
            byte[] bArrNyeBEo = databaseEntry.nyeBEo();
            String strUTIfLNK0 = databaseEntry.uTIfLNK0();
            String strMK94T = databaseEntry.mK94T();
            String strEImdmIyv = databaseEntry.eImdmIyv();
            String strQLLw0g = databaseEntry.qLLw0g();
            UserMetaData userMetaDataF4bPf = databaseEntry.f4bPf();
            com.paytm.android.chat.contact.XbU7b xbU7bZDWsfFRp = databaseEntry.zDWsfFRp();
            boolean zFIz14cTt = databaseEntry.fIz14cTt();
            boolean zSVizei = databaseEntry.sVizei();
            String strRjljd6i = databaseEntry.rjljd6i();
            String strMTWLV = databaseEntry.mTWLV();
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadataDUI84 = databaseEntry.dUI84();
            Boolean boolFk0tr = databaseEntry.fk0tr();
            ChatUserType chatUserTypeOZ7qYn = databaseEntry.oZ7qYn();
            Long lQ1ORKN = databaseEntry.q1ORKN();
            String strOsx7Pl0E = databaseEntry.osx7Pl0E();
            DBUserEntry.ChatContact chatContactZPJpxWz = databaseEntry.zPJpxWz();
            p643v2.MY3jR mY3jR = null;
            if (chatContactZPJpxWz != null) {
                String id2 = chatContactZPJpxWz.getId();
                String name = chatContactZPJpxWz.getName();
                if (id2 != null && name != null) {
                    mY3jR = new p643v2.MY3jR(id2, name, chatContactZPJpxWz.getPhoneNumber(), chatContactZPJpxWz.getProfileImageUri(), chatContactZPJpxWz.getFeatureJson());
                }
            }
            return new VI3TfJlk(cPCSyncStateZ3luKc, strWtGiK9b, strMTWLV, chatUserTypeOZ7qYn, zM7KrVcu, mPCSyncInfoJAM6dcNA, mPCUserSyncStatusEgsKh, strJdF33N, strN84TFkA9, strBsO5Vo, verifiedNameModelYdGaB1bU, primaryBankNameModelETQUrp, strIvfTYNl, strRJCQt16, boolANB31q, strYxejkub, strUYRSwDm, zSVizei, zFIz14cTt, zRrOpSI, bArrNyeBEo, strMK94T, strEImdmIyv, strQLLw0g, userMetaDataF4bPf, strOsx7Pl0E, chatPaymentMetadataDUI84, xbU7bZDWsfFRp, databaseEntry.gA0EO(), boolFk0tr, strRjljd6i, null, mY3jR, lQ1ORKN, databaseEntry.myMyVU(), databaseEntry.rtsRj(), strUTIfLNK0, databaseEntry.eLbhX59K(), null, Long.valueOf(databaseEntry.sgXstV()), Integer.MIN_VALUE, 64, null);
        }

        public final VI3TfJlk eLbhX59K(ChatPayeeUser chatPayeeUser) {
            Intrinsics.checkNotNullParameter(chatPayeeUser, "chatPayeeUser");
            MPCSyncInfo mPCSyncInfo = new MPCSyncInfo("MT", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), null, null, 12, null);
            MPCUserSyncStatus mPCUserSyncStatus = new MPCUserSyncStatus(new MPCSyncInfo("LOCAL", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), null, null, 12, null), null, mPCSyncInfo, null, null, null, null);
            String name = chatPayeeUser instanceof BankChatPayeeUser ? ((BankChatPayeeUser) chatPayeeUser).getName() : "";
            if (chatPayeeUser instanceof CustomerChatPayeeUser) {
                name = ((CustomerChatPayeeUser) chatPayeeUser).getName();
            }
            if (chatPayeeUser instanceof VpaChatPayeeUser) {
                name = ((VpaChatPayeeUser) chatPayeeUser).getName();
            }
            if (chatPayeeUser instanceof MerchantChatPayeeUser) {
                name = ((MerchantChatPayeeUser) chatPayeeUser).getName();
            }
            String str = null;
            VI3TfJlk vI3TfJlk = new VI3TfJlk(CPCSyncState.UNSYNCED, str, chatPayeeUser.getIdentifier(), chatPayeeUser.getType(), false, mPCSyncInfo, mPCUserSyncStatus, name, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -240, 255, null);
            vI3TfJlk.r5PETn(vI3TfJlk.z3luKc(chatPayeeUser));
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadataMyMyVU = vI3TfJlk.myMyVU();
            if ((chatPaymentMetadataMyMyVU != null ? chatPaymentMetadataMyMyVU.getDisplayName() : null) != null) {
                DBUserEntry.ChatPaymentMetadata chatPaymentMetadataMyMyVU2 = vI3TfJlk.myMyVU();
                vI3TfJlk.o2Yc6s8(chatPaymentMetadataMyMyVU2 != null ? chatPaymentMetadataMyMyVU2.getDisplayName() : null);
            }
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadataMyMyVU3 = vI3TfJlk.myMyVU();
            if ((chatPaymentMetadataMyMyVU3 != null ? chatPaymentMetadataMyMyVU3.getDisplayPicture() : null) != null) {
                DBUserEntry.ChatPaymentMetadata chatPaymentMetadataMyMyVU4 = vI3TfJlk.myMyVU();
                vI3TfJlk.cSo0B(chatPaymentMetadataMyMyVU4 != null ? chatPaymentMetadataMyMyVU4.getDisplayPicture() : null);
            }
            return vI3TfJlk;
        }

        public final VI3TfJlk eszJ2B0a(ParticipantProfile user) {
            Intrinsics.checkNotNullParameter(user, "user");
            MPCSyncInfo mPCSyncInfo = new MPCSyncInfo("SENDBIRD", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), null, null, 12, null);
            UserMetaData userMetaData = new UserMetaData(null, null, null, null, null, null, null, null, 255, null);
            userMetaData.setRegistrationStatus(RegistrationStatus.INSTANCE.eszJ2B0a(user.getRegistrationStatus()));
            userMetaData.setUserType(UserType.INSTANCE.aXYSYCVY(user.getType()));
            CPCSyncState cPCSyncState = CPCSyncState.SYNCED;
            boolean zAreEqual = Intrinsics.areEqual(N2.MY3jR.eszJ2B0a().mK94T().c1pvtY(), user.getSbUserId());
            return new VI3TfJlk(cPCSyncState, user.getSbUserId(), null, null, zAreEqual, mPCSyncInfo, new MPCUserSyncStatus(null, mPCSyncInfo, null, null, null, null, null), user.getPfName(), null, null, null, null, user.getImageUrl(), null, null, null, null, false, false, false, null, null, null, null, userMetaData, null, null, null, null, null, null, UserRole.NONE, null, null, null, null, null, null, ChannelMemberState.NONE, null, 1055264524, 191, null);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatUserType.values().length];
            try {
                iArr[ChatUserType.BANK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatUserType.CUSTOMER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatUserType.VPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatUserType.MOBILE_NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatUserType.MERCHANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[UserType.values().length];
            try {
                iArr2[UserType.CUSTOMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[UserType.MERCHANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[UserType.STORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[UserType.VPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[UserType.VPAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[UserType.BANK.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[UserType.CHANNEL.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[UserType.STOCKS.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public /* synthetic */ VI3TfJlk(CPCSyncState cPCSyncState, String str, String str2, ChatUserType chatUserType, boolean z10, MPCSyncInfo mPCSyncInfo, MPCUserSyncStatus mPCUserSyncStatus, String str3, String str4, String str5, DBUserEntry.VerifiedNameModel verifiedNameModel, DBUserEntry.PrimaryBankNameModel primaryBankNameModel, String str6, String str7, Boolean bool, String str8, String str9, boolean z11, boolean z12, boolean z13, byte[] bArr, String str10, String str11, String str12, UserMetaData userMetaData, String str13, DBUserEntry.ChatPaymentMetadata chatPaymentMetadata, com.paytm.android.chat.contact.XbU7b xbU7b, Boolean bool2, Boolean bool3, String str14, UserRole userRole, p643v2.MY3jR mY3jR, Long l10, String str15, String str16, String str17, Integer num, ChannelMemberState channelMemberState, Long l11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cPCSyncState, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : chatUserType, (i10 & 16) != 0 ? false : z10, mPCSyncInfo, mPCUserSyncStatus, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? null : str4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : verifiedNameModel, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : primaryBankNameModel, (i10 & 4096) != 0 ? null : str6, (i10 & 8192) != 0 ? null : str7, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : bool, (32768 & i10) != 0 ? null : str8, (65536 & i10) != 0 ? null : str9, (131072 & i10) != 0 ? false : z11, (262144 & i10) != 0 ? false : z12, (524288 & i10) != 0 ? false : z13, (1048576 & i10) != 0 ? null : bArr, (2097152 & i10) != 0 ? null : str10, (4194304 & i10) != 0 ? null : str11, (8388608 & i10) != 0 ? null : str12, (16777216 & i10) != 0 ? null : userMetaData, (33554432 & i10) != 0 ? null : str13, (67108864 & i10) != 0 ? null : chatPaymentMetadata, (134217728 & i10) != 0 ? null : xbU7b, (268435456 & i10) != 0 ? null : bool2, (536870912 & i10) != 0 ? null : bool3, (1073741824 & i10) != 0 ? null : str14, (i10 & Integer.MIN_VALUE) != 0 ? UserRole.UNKNOWN : userRole, (i11 & 1) != 0 ? null : mY3jR, (i11 & 2) != 0 ? null : l10, (i11 & 4) != 0 ? null : str15, (i11 & 8) != 0 ? null : str16, (i11 & 16) != 0 ? null : str17, (i11 & 32) != 0 ? null : num, (i11 & 64) != 0 ? ChannelMemberState.NONE : channelMemberState, (i11 & 128) != 0 ? null : l11);
    }

    public static final String akPTh9t(VI3TfJlk vI3TfJlk) {
        return hOK23P5(vI3TfJlk);
    }

    public static final String baBvqf(VI3TfJlk vI3TfJlk) {
        return hOK23P5(vI3TfJlk);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    public static final String bzHsCEa(Regex regex, VI3TfJlk vI3TfJlk, p643v2.MY3jR mY3jR) {
        String strZDWsfFRp;
        String str;
        Boolean bool;
        Boolean bool2;
        String strGA0EO;
        if (regex.matches(String.valueOf(vI3TfJlk.oZ7qYn))) {
            if (mY3jR != null) {
                strZDWsfFRp = mY3jR.zDWsfFRp();
            } else {
                strZDWsfFRp = null;
            }
            if ((strZDWsfFRp == null && strZDWsfFRp.length() != 0) || ((str = vI3TfJlk.bsO5Vo) != null && str.length() != 0)) {
                bool = vI3TfJlk.jdF33N;
                bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2) || (N2.MY3jR.eszJ2B0a().eImdmIyv().bJd1xA() && Intrinsics.areEqual(vI3TfJlk.wtGiK9b, bool2))) {
                    strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(mY3jR != null ? mY3jR.zDWsfFRp() : null);
                    if (strGA0EO == null) {
                        return vI3TfJlk.bsO5Vo;
                    }
                    return strGA0EO;
                }
            }
        } else {
            UserMetaData userMetaData = vI3TfJlk.eImdmIyv;
            if (regex.matches(String.valueOf(userMetaData != null ? userMetaData.getName() : null))) {
                if (mY3jR != null) {
                    strZDWsfFRp = mY3jR.zDWsfFRp();
                } else {
                    strZDWsfFRp = null;
                }
                if (strZDWsfFRp == null) {
                    bool = vI3TfJlk.jdF33N;
                    bool2 = Boolean.TRUE;
                    if (!Intrinsics.areEqual(bool, bool2)) {
                    }
                    strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(mY3jR != null ? mY3jR.zDWsfFRp() : null);
                    if (strGA0EO == null) {
                        return vI3TfJlk.bsO5Vo;
                    }
                    return strGA0EO;
                }
                bool = vI3TfJlk.jdF33N;
                bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(bool, bool2)) {
                }
                strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(mY3jR != null ? mY3jR.zDWsfFRp() : null);
                if (strGA0EO == null) {
                    return vI3TfJlk.bsO5Vo;
                }
                return strGA0EO;
            }
        }
        return vI3TfJlk.oZ7qYn;
    }

    public static final String cn2fu(Regex regex, VI3TfJlk vI3TfJlk, p643v2.MY3jR mY3jR) {
        return bzHsCEa(regex, vI3TfJlk, mY3jR);
    }

    public static final String dhljW(VI3TfJlk vI3TfJlk) {
        return hOK23P5(vI3TfJlk);
    }

    public static final String gOqrBax(p643v2.MY3jR mY3jR) {
        return com.paytm.android.chat.Bv3FS.gA0EO(mY3jR != null ? mY3jR.eLbhX59K() : null);
    }

    public static final String gbFHS2() {
        return N2.MY3jR.eszJ2B0a().uTIfLNK0().getString(LksRT6.chat_self_transfer_text);
    }

    public static final String hOK23P5(VI3TfJlk vI3TfJlk) {
        return com.paytm.android.chat.Bv3FS.gA0EO(vI3TfJlk.rjljd6i);
    }

    public static final String htsFy(Regex regex, VI3TfJlk vI3TfJlk, p643v2.MY3jR mY3jR) {
        return bzHsCEa(regex, vI3TfJlk, mY3jR);
    }

    public static final String jNLC3lHE(p643v2.MY3jR mY3jR) {
        return gOqrBax(mY3jR);
    }

    public static final String kOOHmYh(p672w2.U080F u080f, VI3TfJlk vI3TfJlk) {
        return m7KrVcu(u080f, vI3TfJlk);
    }

    public static final String m7KrVcu(p672w2.U080F u080f, VI3TfJlk vI3TfJlk) {
        if (u080f != null) {
            return vI3TfJlk.u4hrVG5i(u080f);
        }
        return null;
    }

    public static final String oFBLnx7(Regex regex, VI3TfJlk vI3TfJlk, p643v2.MY3jR mY3jR) {
        return bzHsCEa(regex, vI3TfJlk, mY3jR);
    }

    public static final String oqgjooY(p643v2.MY3jR mY3jR) {
        return gOqrBax(mY3jR);
    }

    public static final String pXVfQS(Regex regex, VI3TfJlk vI3TfJlk, p643v2.MY3jR mY3jR) {
        return bzHsCEa(regex, vI3TfJlk, mY3jR);
    }

    public static final String qCP0O(VI3TfJlk vI3TfJlk) {
        return hOK23P5(vI3TfJlk);
    }

    public static final String rrOpSI(p672w2.U080F u080f, Regex regex, VI3TfJlk vI3TfJlk, p643v2.MY3jR mY3jR) {
        ChannelMetaData channelMetaDataPXVfQS;
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO((u080f == null || (channelMetaDataPXVfQS = u080f.pXVfQS()) == null) ? null : channelMetaDataPXVfQS.getChannelName());
        return strGA0EO == null ? bzHsCEa(regex, vI3TfJlk, mY3jR) : strGA0EO;
    }

    public static final String supclA(VI3TfJlk vI3TfJlk, Regex regex, p643v2.MY3jR mY3jR) {
        return yiLiUsMh(vI3TfJlk, regex, mY3jR);
    }

    public static final String wZvYQ(Regex regex, VI3TfJlk vI3TfJlk, p643v2.MY3jR mY3jR) {
        return bzHsCEa(regex, vI3TfJlk, mY3jR);
    }

    public static final String yiLiUsMh(VI3TfJlk vI3TfJlk, Regex regex, p643v2.MY3jR mY3jR) {
        UserMetaData userMetaData = vI3TfJlk.eImdmIyv;
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(userMetaData != null ? userMetaData.getName() : null);
        return strGA0EO == null ? bzHsCEa(regex, vI3TfJlk, mY3jR) : strGA0EO;
    }

    public static final String zlPyDfl(p672w2.U080F u080f, Regex regex, VI3TfJlk vI3TfJlk, p643v2.MY3jR mY3jR) {
        return rrOpSI(u080f, regex, vI3TfJlk, mY3jR);
    }

    public final DBUserEntry.VerifiedNameModel aB0u11() {
        return this.qLLw0g;
    }

    public final ChannelMemberState aNB31q() {
        return this.sgXstV;
    }

    public final String ajI4U(String str, p643v2.MY3jR mY3jR) {
        String strGA0EO;
        String logoUrl;
        String strGA0EO2;
        String strGA0EO3;
        String str2 = this.zPJpxWz;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            return this.zPJpxWz;
        }
        UserMetaData userMetaData = this.eImdmIyv;
        UserType userType = userMetaData != null ? userMetaData.getUserType() : null;
        switch (userType == null ? -1 : RFQ3AA8.aXYSYCVY[userType.ordinal()]) {
            case 1:
                String str3 = this.uTIfLNK0;
                if (str3 != null && (strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(str3)) != null) {
                    return strGA0EO;
                }
                if (mY3jR != null) {
                    return mY3jR.ivfTYNl();
                }
                return null;
            case 2:
            case 3:
            case 7:
                if (Intrinsics.areEqual(str, "p2c::self_transfer")) {
                    String str4 = this.uTIfLNK0;
                    if (str4 != null) {
                        return com.paytm.android.chat.Bv3FS.gA0EO(str4);
                    }
                    return null;
                }
                UserMetaData userMetaData2 = this.eImdmIyv;
                if (userMetaData2 != null && (logoUrl = userMetaData2.getLogoUrl()) != null && (strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(logoUrl)) != null) {
                    return strGA0EO2;
                }
                String str5 = this.uTIfLNK0;
                String strGA0EO4 = str5 != null ? com.paytm.android.chat.Bv3FS.gA0EO(str5) : null;
                if (strGA0EO4 != null) {
                    return strGA0EO4;
                }
                if (mY3jR != null) {
                    return mY3jR.ivfTYNl();
                }
                return null;
            case 4:
            case 5:
            case 6:
            case 8:
                String str6 = this.uTIfLNK0;
                if (str6 != null) {
                    return com.paytm.android.chat.Bv3FS.gA0EO(str6);
                }
                return null;
            default:
                String str7 = this.uTIfLNK0;
                if (str7 != null && (strGA0EO3 = com.paytm.android.chat.Bv3FS.gA0EO(str7)) != null) {
                    return strGA0EO3;
                }
                if (mY3jR != null) {
                    return mY3jR.ivfTYNl();
                }
                return null;
        }
    }

    public final UserMetaData asrpyB() {
        return this.eImdmIyv;
    }

    public final TPlO3 ax4dV(p672w2.U080F channel, p643v2.MY3jR mY3jR) {
        UserType userType;
        String strZDWsfFRp;
        RegistrationStatus registrationStatus;
        UserMetaData userMetaData;
        String name;
        String name2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        UserMetaData userMetaData2 = this.eImdmIyv;
        String strSVizei = sVizei(channel, mY3jR, (userMetaData2 == null || (name2 = userMetaData2.getName()) == null || !StringsKt.startsWith$default(name2, ku.XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null)) ? AppUtilKt.eImdmIyv() : AppUtilKt.mK94T());
        Pair pairELbhX59K = Yc.W7Cnq5.eLbhX59K(strSVizei == null ? "" : strSVizei);
        UserMetaData userMetaData3 = this.eImdmIyv;
        if (userMetaData3 == null || (userType = userMetaData3.getUserType()) == null) {
            userType = UserType.CUSTOMER;
        }
        String strAXYSYCVY = aXYSYCVY();
        if (mY3jR == null || (strZDWsfFRp = mY3jR.zDWsfFRp()) == null) {
            strZDWsfFRp = this.bsO5Vo;
        }
        UserMetaData userMetaData4 = this.eImdmIyv;
        if (userMetaData4 == null || (registrationStatus = userMetaData4.getRegistrationStatus()) == null) {
            registrationStatus = RegistrationStatus.COMPLETE;
        }
        RegistrationStatus registrationStatus2 = registrationStatus;
        UserMetaData userMetaData5 = this.eImdmIyv;
        String locationString = userMetaData5 != null ? userMetaData5.getLocationString() : null;
        UserMetaData userMetaData6 = this.eImdmIyv;
        String addressString = userMetaData6 != null ? userMetaData6.getAddressString() : null;
        UserMetaData userMetaData7 = this.eImdmIyv;
        String paytmChannelId = userMetaData7 != null ? userMetaData7.getPaytmChannelId() : null;
        UserMetaData userMetaData8 = this.eImdmIyv;
        boolean z10 = ((userMetaData8 == null || (name = userMetaData8.getName()) == null) ? null : com.paytm.android.chat.Bv3FS.gA0EO(name)) != null;
        Boolean bool = this.jdF33N;
        Boolean bool2 = Boolean.TRUE;
        boolean z11 = !Intrinsics.areEqual(bool, bool2) && mY3jR == null;
        boolean zAreEqual = Intrinsics.areEqual(this.wtGiK9b, bool2);
        p217h2.RFQ3AA8 rfq3aa8 = new p217h2.RFQ3AA8(pairELbhX59K);
        String strAjI4U = ajI4U(channel.fIz14cTt(), mY3jR);
        boolean z12 = mY3jR != null;
        String name3 = ((userType == UserType.MERCHANT || userType == UserType.CHANNEL || userType == UserType.STORE) && (userMetaData = this.eImdmIyv) != null) ? userMetaData.getName() : null;
        String strU4hrVG5i = u4hrVG5i(channel);
        DBUserEntry.PrimaryBankNameModel primaryBankNameModel = this.q1ORKN;
        return new TPlO3(strAXYSYCVY, z12, rfq3aa8, strZDWsfFRp, userType, locationString, addressString, paytmChannelId, z10, name3, z11, zAreEqual, registrationStatus2, strSVizei, strAjI4U, this, strU4hrVG5i, primaryBankNameModel != null ? primaryBankNameModel.getPrimaryBankName() : null, mY3jR != null ? mY3jR.eLbhX59K() : null, false, this.ivfTYNl, false, false, null, false, this.mK94T, f4bPf(), null, this.f4bPf, null, eszJ2B0a(), 703070208, null);
    }

    public final void bJd1xA(boolean z10) {
        this.oyaOvpOs = z10;
    }

    public final MPCUserSyncStatus cNOKsX() {
        return this.dUI84;
    }

    public final void cSo0B(String str) {
        this.zPJpxWz = str;
    }

    public final String ceTXybVl() {
        return this.uTIfLNK0;
    }

    public final String d3penA() {
        return this.mK94T;
    }

    public final String e13FQ6() {
        return this.bsO5Vo;
    }

    public final void eTQUrp(VI3TfJlk vI3TfJlk) {
        MPCSyncInfo getPaymentInfoSync = vI3TfJlk.dUI84.getGetPaymentInfoSync();
        if (getPaymentInfoSync == null) {
            getPaymentInfoSync = new MPCSyncInfo("PAYMENT_INFO", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), null, null, 12, null);
        }
        this.dUI84.setGetPaymentInfoSync(getPaymentInfoSync);
        this.d3penA = vI3TfJlk.d3penA;
        this.ceTXybVl = vI3TfJlk.ceTXybVl;
    }

    public final Integer egsKh() {
        return this.myMyVU;
    }

    public final ChatPayeeUser f4bPf() {
        String str;
        String strZDWsfFRp = zDWsfFRp();
        if (strZDWsfFRp == null) {
            return null;
        }
        int i10 = RFQ3AA8.eszJ2B0a[ChatUserType.valueOf(strZDWsfFRp).ordinal()];
        if (i10 == 1) {
            if (!fk0tr(ChatUserType.BANK)) {
                return null;
            }
            String strEszJ2B0a = eszJ2B0a();
            String str2 = strEszJ2B0a == null ? "" : strEszJ2B0a;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata = this.eTQUrp;
            String accRefId = chatPaymentMetadata != null ? chatPaymentMetadata.getAccRefId() : null;
            String str3 = accRefId == null ? "" : accRefId;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata2 = this.eTQUrp;
            String bankLogoUrl = chatPaymentMetadata2 != null ? chatPaymentMetadata2.getBankLogoUrl() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata3 = this.eTQUrp;
            String bankName = chatPaymentMetadata3 != null ? chatPaymentMetadata3.getBankName() : null;
            String str4 = bankName == null ? "" : bankName;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata4 = this.eTQUrp;
            String ifsc = chatPaymentMetadata4 != null ? chatPaymentMetadata4.getIfsc() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata5 = this.eTQUrp;
            String maskedAccNo = chatPaymentMetadata5 != null ? chatPaymentMetadata5.getMaskedAccNo() : null;
            String str5 = maskedAccNo == null ? "" : maskedAccNo;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata6 = this.eTQUrp;
            String mobileNo = chatPaymentMetadata6 != null ? chatPaymentMetadata6.getMobileNo() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata7 = this.eTQUrp;
            String name = chatPaymentMetadata7 != null ? chatPaymentMetadata7.getName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata8 = this.eTQUrp;
            String displayName = chatPaymentMetadata8 != null ? chatPaymentMetadata8.getDisplayName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata9 = this.eTQUrp;
            return new BankChatPayeeUser(str2, str4, str3, str5, name, mobileNo, bankLogoUrl, ifsc, displayName, chatPaymentMetadata9 != null ? chatPaymentMetadata9.getDisplayPicture() : null);
        }
        if (i10 == 2) {
            if (!fk0tr(ChatUserType.CUSTOMER)) {
                return null;
            }
            String strEszJ2B0a2 = eszJ2B0a();
            String str6 = strEszJ2B0a2 == null ? "" : strEszJ2B0a2;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata10 = this.eTQUrp;
            String mobileNo2 = chatPaymentMetadata10 != null ? chatPaymentMetadata10.getMobileNo() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata11 = this.eTQUrp;
            String name2 = chatPaymentMetadata11 != null ? chatPaymentMetadata11.getName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata12 = this.eTQUrp;
            String displayName2 = chatPaymentMetadata12 != null ? chatPaymentMetadata12.getDisplayName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata13 = this.eTQUrp;
            return new CustomerChatPayeeUser(str6, name2, mobileNo2, displayName2, chatPaymentMetadata13 != null ? chatPaymentMetadata13.getDisplayPicture() : null);
        }
        if (i10 == 3) {
            if (!fk0tr(ChatUserType.VPA)) {
                return null;
            }
            String strEszJ2B0a3 = eszJ2B0a();
            String str7 = strEszJ2B0a3 == null ? "" : strEszJ2B0a3;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata14 = this.eTQUrp;
            Boolean boolIsVerifiedMerchant = chatPaymentMetadata14 != null ? chatPaymentMetadata14.isVerifiedMerchant() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata15 = this.eTQUrp;
            String mid = chatPaymentMetadata15 != null ? chatPaymentMetadata15.getMid() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata16 = this.eTQUrp;
            String name3 = chatPaymentMetadata16 != null ? chatPaymentMetadata16.getName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata17 = this.eTQUrp;
            String txnCategory = chatPaymentMetadata17 != null ? chatPaymentMetadata17.getTxnCategory() : null;
            String str8 = txnCategory == null ? "" : txnCategory;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata18 = this.eTQUrp;
            String vpa = chatPaymentMetadata18 != null ? chatPaymentMetadata18.getVpa() : null;
            String str9 = vpa == null ? "" : vpa;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata19 = this.eTQUrp;
            String bankName2 = chatPaymentMetadata19 != null ? chatPaymentMetadata19.getBankName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata20 = this.eTQUrp;
            String displayName3 = chatPaymentMetadata20 != null ? chatPaymentMetadata20.getDisplayName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata21 = this.eTQUrp;
            return new VpaChatPayeeUser(str7, str9, str8, name3, mid, bankName2, boolIsVerifiedMerchant, displayName3, chatPaymentMetadata21 != null ? chatPaymentMetadata21.getDisplayPicture() : null);
        }
        if (i10 == 4) {
            if (!fk0tr(ChatUserType.MOBILE_NUMBER)) {
                return null;
            }
            String strEszJ2B0a4 = eszJ2B0a();
            str = strEszJ2B0a4 != null ? strEszJ2B0a4 : "";
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata22 = this.eTQUrp;
            String name4 = chatPaymentMetadata22 != null ? chatPaymentMetadata22.getName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata23 = this.eTQUrp;
            String displayName4 = chatPaymentMetadata23 != null ? chatPaymentMetadata23.getDisplayName() : null;
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata24 = this.eTQUrp;
            return new MobileNumberChatPayeeUser(str, name4, displayName4, chatPaymentMetadata24 != null ? chatPaymentMetadata24.getDisplayPicture() : null);
        }
        if (i10 != 5 || !fk0tr(ChatUserType.MERCHANT)) {
            return null;
        }
        String strEszJ2B0a5 = eszJ2B0a();
        if (strEszJ2B0a5 == null) {
            strEszJ2B0a5 = "";
        }
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata25 = this.eTQUrp;
        String name5 = chatPaymentMetadata25 != null ? chatPaymentMetadata25.getName() : null;
        str = name5 != null ? name5 : "";
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata26 = this.eTQUrp;
        String displayName5 = chatPaymentMetadata26 != null ? chatPaymentMetadata26.getDisplayName() : null;
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata27 = this.eTQUrp;
        return new MerchantChatPayeeUser(strEszJ2B0a5, str, displayName5, chatPaymentMetadata27 != null ? chatPaymentMetadata27.getDisplayPicture() : null);
    }

    public final String fIz14cTt() {
        return this.zPJpxWz;
    }

    public final boolean fk0tr(ChatUserType chatUserType) {
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata;
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata2;
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata3;
        int i10 = RFQ3AA8.eszJ2B0a[chatUserType.ordinal()];
        if (i10 == 1) {
            if (eszJ2B0a() != null && (chatPaymentMetadata = this.eTQUrp) != null) {
                if ((chatPaymentMetadata != null ? chatPaymentMetadata.getBankName() : null) != null) {
                    DBUserEntry.ChatPaymentMetadata chatPaymentMetadata4 = this.eTQUrp;
                    if ((chatPaymentMetadata4 != null ? chatPaymentMetadata4.getAccRefId() : null) != null) {
                        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata5 = this.eTQUrp;
                        if ((chatPaymentMetadata5 != null ? chatPaymentMetadata5.getMaskedAccNo() : null) != null) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        if (i10 == 2) {
            return eszJ2B0a() != null;
        }
        if (i10 == 3) {
            if (eszJ2B0a() != null && (chatPaymentMetadata2 = this.eTQUrp) != null) {
                if ((chatPaymentMetadata2 != null ? chatPaymentMetadata2.getVpa() : null) != null) {
                    DBUserEntry.ChatPaymentMetadata chatPaymentMetadata6 = this.eTQUrp;
                    if ((chatPaymentMetadata6 != null ? chatPaymentMetadata6.getTxnCategory() : null) != null) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (i10 == 4) {
            return eszJ2B0a() != null;
        }
        if (i10 == 5 && eszJ2B0a() != null && (chatPaymentMetadata3 = this.eTQUrp) != null) {
            if ((chatPaymentMetadata3 != null ? chatPaymentMetadata3.getName() : null) != null) {
                return true;
            }
        }
        return false;
    }

    public final void gA0EO(ChatPayeeUser chatPayeeUser) {
        Intrinsics.checkNotNullParameter(chatPayeeUser, "chatPayeeUser");
        MPCSyncInfo mPCSyncInfo = new MPCSyncInfo("MT", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), null, null, 12, null);
        this.dUI84.setMtSync(mPCSyncInfo);
        this.osx7Pl0E = mPCSyncInfo;
        osx7Pl0E(chatPayeeUser.getIdentifier());
        rjljd6i(chatPayeeUser.getType().name());
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadataZ3luKc = z3luKc(chatPayeeUser);
        this.eTQUrp = chatPaymentMetadataZ3luKc;
        if ((chatPaymentMetadataZ3luKc != null ? chatPaymentMetadataZ3luKc.getDisplayName() : null) != null) {
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata = this.eTQUrp;
            this.rjljd6i = chatPaymentMetadata != null ? chatPaymentMetadata.getDisplayName() : null;
        }
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata2 = this.eTQUrp;
        if ((chatPaymentMetadata2 != null ? chatPaymentMetadata2.getDisplayPicture() : null) != null) {
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata3 = this.eTQUrp;
            this.zPJpxWz = chatPaymentMetadata3 != null ? chatPaymentMetadata3.getDisplayPicture() : null;
        }
    }

    public final void gGesuy64(boolean z10) {
        this.rtsRj = z10;
    }

    public final DBUserEntry h50zL1N() {
        boolean zAreEqual;
        String strAXYSYCVY = p492q2.AAnYcst.aXYSYCVY(p492q2.AAnYcst.eszJ2B0a(aXYSYCVY()));
        String strAXYSYCVY2 = p492q2.AAnYcst.aXYSYCVY(p492q2.AAnYcst.eszJ2B0a(eszJ2B0a()));
        String strAXYSYCVY3 = p492q2.AAnYcst.aXYSYCVY(p492q2.AAnYcst.eszJ2B0a(N2.MY3jR.eszJ2B0a().mK94T().getUserId()));
        String strAXYSYCVY4 = p492q2.AAnYcst.aXYSYCVY(p492q2.AAnYcst.eszJ2B0a(N2.MY3jR.eszJ2B0a().mK94T().eImdmIyv()));
        if (strAXYSYCVY == null || strAXYSYCVY3 == null) {
            zAreEqual = (strAXYSYCVY2 == null || strAXYSYCVY4 == null) ? this.ivfTYNl : Intrinsics.areEqual(strAXYSYCVY2, strAXYSYCVY4);
        } else {
            zAreEqual = Intrinsics.areEqual(strAXYSYCVY, strAXYSYCVY3);
        }
        boolean z10 = zAreEqual;
        String strIvfTYNl = ivfTYNl();
        if (!z10 || strAXYSYCVY != null || strAXYSYCVY3 == null) {
            strAXYSYCVY3 = aXYSYCVY();
        }
        String str = strAXYSYCVY3;
        if (!z10 || strAXYSYCVY2 != null || strAXYSYCVY4 == null) {
            strAXYSYCVY4 = eszJ2B0a();
        }
        String str2 = strAXYSYCVY4;
        CPCSyncState cPCSyncStateELbhX59K = eLbhX59K();
        MPCUserSyncStatus mPCUserSyncStatus = this.dUI84;
        MPCSyncInfo mPCSyncInfo = this.osx7Pl0E;
        String str3 = this.uTIfLNK0;
        String str4 = this.oZ7qYn;
        String strValueOf = String.valueOf(this.uYRSwDm);
        Boolean bool = this.yxejkub;
        String str5 = this.mTWLV;
        String str6 = this.rjljd6i;
        String str7 = this.zPJpxWz;
        String str8 = this.rJCQt16;
        boolean z11 = this.jAM6dcNA;
        boolean z12 = this.rtsRj;
        boolean z13 = this.oyaOvpOs;
        byte[] bArr = this.n84TFkA9;
        String str9 = this.gA0EO;
        String strZDWsfFRp = zDWsfFRp();
        UserMetaData userMetaData = this.eImdmIyv;
        String str10 = this.f4bPf;
        String str11 = this.bsO5Vo;
        String str12 = this.sMxPLer;
        String str13 = this.c1pvtY;
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata = this.eTQUrp;
        DBUserEntry.VerifiedNameModel verifiedNameModel = this.qLLw0g;
        DBUserEntry.PrimaryBankNameModel primaryBankNameModel = this.q1ORKN;
        Boolean bool2 = this.jdF33N;
        String str14 = this.mK94T;
        p643v2.MY3jR mY3jR = this.z3luKc;
        DBUserEntry dBUserEntry = new DBUserEntry(strIvfTYNl, str, str2, 0L, z10, cPCSyncStateELbhX59K, mPCSyncInfo, mPCUserSyncStatus, strZDWsfFRp, str3, false, str4, str6, str7, null, strValueOf, bool, str5, str8, z11, z12, str9, z13, bArr, str10, str11, str12, str13, userMetaData, null, null, verifiedNameModel, primaryBankNameModel, chatPaymentMetadata, bool2, mY3jR != null ? new DBUserEntry.ChatContact(mY3jR.aXYSYCVY(), mY3jR.eLbhX59K(), mY3jR.zDWsfFRp(), mY3jR.ivfTYNl(), mY3jR.eszJ2B0a()) : null, this.egsKh, str14, this.ceTXybVl, this.d3penA, this.wtGiK9b, 1610630152, 0, null);
        dBUserEntry.gOqrBax(this.nyeBEo);
        dBUserEntry.yiLiUsMh(this.myMyVU);
        return dBUserEntry;
    }

    public final String iQPti() {
        return this.oZ7qYn;
    }

    public final void jdF33N(com.paytm.android.chat.bean.jsonbean.U080F userInfoApiData, String str) {
        String json;
        p217h2.SFMiYa sFMiYa;
        p217h2.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(userInfoApiData, "userInfoApiData");
        long jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
        Long cacheTTL = userInfoApiData.getCacheTTL();
        Long lValueOf = (cacheTTL == null || cacheTTL.longValue() <= 0) ? null : Long.valueOf(TimeUnit.SECONDS.toMillis(cacheTTL.longValue()) + jEszJ2B0a);
        try {
            json = AppUtilKt.sMxPLer().toJson(userInfoApiData);
        } catch (Exception unused) {
            json = null;
        }
        MPCSyncInfo mPCSyncInfo = new MPCSyncInfo("GETINFO", jEszJ2B0a, lValueOf, json);
        MPCSyncInfo mPCSyncInfoCopy$default = MPCSyncInfo.copy$default(mPCSyncInfo, "PAYMENT_INFO", 0L, null, null, 14, null);
        this.dUI84.setGetInfoSync(mPCSyncInfo);
        this.dUI84.setGetPaymentInfoSync(mPCSyncInfoCopy$default);
        this.osx7Pl0E = new MPCSyncInfo(mPCSyncInfo.getSource(), mPCSyncInfo.getTimeStamp(), null, null, 12, null);
        oZ7qYn(CPCSyncState.SYNCED);
        String imageUrl = userInfoApiData.getImageUrl();
        if (imageUrl != null && imageUrl.length() != 0) {
            this.uTIfLNK0 = userInfoApiData.getImageUrl();
        }
        this.f4bPf = userInfoApiData.getCountryCode();
        this.bsO5Vo = userInfoApiData.getPhoneNumber();
        this.mK94T = userInfoApiData.getBankSubtitle();
        HashMap<String, p217h2.SFMiYa> userExtraDataMap = userInfoApiData.getUserExtraDataMap();
        this.ceTXybVl = (userExtraDataMap == null || (sFMiYa2 = userExtraDataMap.get("1")) == null) ? null : sFMiYa2.getPayStatus();
        HashMap<String, p217h2.SFMiYa> userExtraDataMap2 = userInfoApiData.getUserExtraDataMap();
        this.d3penA = (userExtraDataMap2 == null || (sFMiYa = userExtraDataMap2.get("1")) == null) ? null : sFMiYa.getMasterPayStatus();
        this.wtGiK9b = str != null ? Boolean.valueOf(StringsKt.equals(str, userInfoApiData.getMobileNumberHash(), false)) : null;
        this.myMyVU = userInfoApiData.getAccRefIdType();
        I2.RFQ3AA8 userPaymentDataModel = userInfoApiData.getUserPaymentDataModel();
        if (userPaymentDataModel != null) {
            rjljd6i(userPaymentDataModel.getType());
            osx7Pl0E(userPaymentDataModel.getIdentifier());
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata = new DBUserEntry.ChatPaymentMetadata(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
            chatPaymentMetadata.setName(userPaymentDataModel.getName());
            chatPaymentMetadata.setMobileNo(userPaymentDataModel.getMobileNumber());
            chatPaymentMetadata.setBankName(userPaymentDataModel.getBankName());
            chatPaymentMetadata.setMaskedAccNo(userPaymentDataModel.getMaskedAccNo());
            chatPaymentMetadata.setBankLogoUrl(userPaymentDataModel.getBankLogoUrl());
            chatPaymentMetadata.setAccRefId(userPaymentDataModel.getAccRefId());
            chatPaymentMetadata.setIfsc(userPaymentDataModel.getIfsc());
            chatPaymentMetadata.setVpa(userPaymentDataModel.getVpa());
            chatPaymentMetadata.setMid(userPaymentDataModel.getMid());
            chatPaymentMetadata.setVerifiedMerchant(userPaymentDataModel.getIsVerifiedMerchant());
            chatPaymentMetadata.setTxnCategory(userPaymentDataModel.getTxnCategory());
            this.eTQUrp = chatPaymentMetadata;
        }
    }

    public final void jwHWK(boolean z10) {
        this.jAM6dcNA = z10;
    }

    public final Long k1RnCK1W() {
        return this.ydGaB1bU;
    }

    public final void mK94T(VI3TfJlk vI3TfJlk) {
        MPCSyncInfo getInfoSync = vI3TfJlk.dUI84.getGetInfoSync();
        if (getInfoSync == null) {
            getInfoSync = new MPCSyncInfo("GETINFO", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), null, null, 12, null);
        }
        MPCSyncInfo getPaymentInfoSync = vI3TfJlk.dUI84.getGetPaymentInfoSync();
        if (getPaymentInfoSync == null) {
            getPaymentInfoSync = new MPCSyncInfo("PAYMENT_INFO", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), null, null, 12, null);
        }
        this.dUI84.setGetInfoSync(getInfoSync);
        this.dUI84.setGetPaymentInfoSync(getPaymentInfoSync);
        oZ7qYn(CPCSyncState.SYNCED);
        this.osx7Pl0E = new MPCSyncInfo(getInfoSync.getSource(), getInfoSync.getTimeStamp(), null, null, 12, null);
        this.oZ7qYn = vI3TfJlk.oZ7qYn;
        String str = vI3TfJlk.uTIfLNK0;
        if (str != null && str.length() != 0) {
            this.uTIfLNK0 = vI3TfJlk.uTIfLNK0;
        }
        this.f4bPf = vI3TfJlk.f4bPf;
        this.bsO5Vo = vI3TfJlk.bsO5Vo;
        osx7Pl0E(vI3TfJlk.eszJ2B0a());
        rjljd6i(vI3TfJlk.zDWsfFRp());
        osx7Pl0E(vI3TfJlk.eszJ2B0a());
        this.eTQUrp = vI3TfJlk.eTQUrp;
        this.mK94T = vI3TfJlk.mK94T;
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata = vI3TfJlk.eTQUrp;
        if ((chatPaymentMetadata != null ? chatPaymentMetadata.getDisplayName() : null) != null) {
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata2 = vI3TfJlk.eTQUrp;
            this.rjljd6i = chatPaymentMetadata2 != null ? chatPaymentMetadata2.getDisplayName() : null;
        }
        DBUserEntry.ChatPaymentMetadata chatPaymentMetadata3 = vI3TfJlk.eTQUrp;
        if ((chatPaymentMetadata3 != null ? chatPaymentMetadata3.getDisplayPicture() : null) != null) {
            DBUserEntry.ChatPaymentMetadata chatPaymentMetadata4 = vI3TfJlk.eTQUrp;
            this.zPJpxWz = chatPaymentMetadata4 != null ? chatPaymentMetadata4.getDisplayPicture() : null;
        }
        this.d3penA = vI3TfJlk.d3penA;
        this.ceTXybVl = vI3TfJlk.ceTXybVl;
        this.wtGiK9b = vI3TfJlk.wtGiK9b;
        this.myMyVU = vI3TfJlk.myMyVU;
    }

    public final DBUserEntry.ChatPaymentMetadata myMyVU() {
        return this.eTQUrp;
    }

    public final boolean nZaGFW() {
        String strEszJ2B0a;
        String strZDWsfFRp = zDWsfFRp();
        return (strZDWsfFRp == null || StringsKt.isBlank(strZDWsfFRp) || (strEszJ2B0a = eszJ2B0a()) == null || StringsKt.isBlank(strEszJ2B0a)) ? false : true;
    }

    public final void nyeBEo(VI3TfJlk vI3TfJlk) {
        ChatPayeeUser chatPayeeUserF4bPf = vI3TfJlk.f4bPf();
        if (chatPayeeUserF4bPf != null) {
            gA0EO(chatPayeeUserF4bPf);
        }
    }

    public final void o2Yc6s8(String str) {
        this.rjljd6i = str;
    }

    public final void oG3PNj(Integer num) {
        this.myMyVU = num;
    }

    public final void oZuW0(DBUserEntry.PrimaryBankNameModel primaryBankNameModel) {
        this.q1ORKN = primaryBankNameModel;
    }

    public final AAnYcst pGHyP(MPCSyncInfo mPCSyncInfo) {
        if (mPCSyncInfo == null) {
            return AAnYcst.NOT_AVAILABLE;
        }
        Long cacheExpiryTs = mPCSyncInfo.getCacheExpiryTs();
        return (cacheExpiryTs != null ? cacheExpiryTs.longValue() : -1L) <= com.paytm.android.chat.utils.SFMiYa.eszJ2B0a() ? AAnYcst.EXPIRED : AAnYcst.NOT_EXPIRED;
    }

    public final UserRole pIeOLUO0() {
        return this.fk0tr;
    }

    public final void pfHToxF(boolean z10) {
        this.ivfTYNl = z10;
    }

    public final boolean pv6OM() {
        return this.ivfTYNl;
    }

    public final void pwNLHN6(DBUserEntry.VerifiedNameModel verifiedNameModel) {
        this.qLLw0g = verifiedNameModel;
    }

    public final void r5PETn(DBUserEntry.ChatPaymentMetadata chatPaymentMetadata) {
        this.eTQUrp = chatPaymentMetadata;
    }

    public final Boolean rCZ0V() {
        return this.jdF33N;
    }

    public final void rD35B(Boolean bool) {
        this.jdF33N = bool;
    }

    public final boolean rE2D9ww() {
        return this.aNB31q;
    }

    public final String sVizei(final p672w2.U080F u080f, final p643v2.MY3jR mY3jR, final Regex maskedNumberRegex) {
        UserType userType;
        Intrinsics.checkNotNullParameter(maskedNumberRegex, "maskedNumberRegex");
        UserMetaData userMetaData = this.eImdmIyv;
        if (userMetaData == null || (userType = userMetaData.getUserType()) == null) {
            userType = UserType.CUSTOMER;
        }
        switch (RFQ3AA8.aXYSYCVY[userType.ordinal()]) {
            case 1:
            case 2:
                return AppUtilKt.z3luKc(new Function0() { // from class: G2.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.qCP0O(this.njNibPNp);
                    }
                }, new Function0() { // from class: G2.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.jNLC3lHE(mY3jR);
                    }
                }, new Function0() { // from class: G2.VVpVRy
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.kOOHmYh(u080f, this);
                    }
                }, new Function0() { // from class: G2.SFMiYa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.wZvYQ(maskedNumberRegex, this, mY3jR);
                    }
                });
            case 3:
                return AppUtilKt.z3luKc(new Function0() { // from class: G2.U080F
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.akPTh9t(this.njNibPNp);
                    }
                }, new Function0() { // from class: G2.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.oqgjooY(mY3jR);
                    }
                }, new Function0() { // from class: G2.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.htsFy(maskedNumberRegex, this, mY3jR);
                    }
                });
            case 4:
            case 5:
                return AppUtilKt.z3luKc(new Function0() { // from class: G2.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.dhljW(this.njNibPNp);
                    }
                }, new Function0() { // from class: G2.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.pXVfQS(maskedNumberRegex, this, mY3jR);
                    }
                });
            case 6:
                return AppUtilKt.z3luKc(new Function0() { // from class: G2.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.baBvqf(this.njNibPNp);
                    }
                }, new Function0() { // from class: G2.W7Cnq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.zlPyDfl(u080f, maskedNumberRegex, this, mY3jR);
                    }
                }, new Function0() { // from class: G2.GU39Hcg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.oFBLnx7(maskedNumberRegex, this, mY3jR);
                    }
                });
            case 7:
                return Intrinsics.areEqual(u080f != null ? u080f.fIz14cTt() : null, "p2c::self_transfer") ? AppUtilKt.z3luKc(new Function0() { // from class: G2.HicDZW
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.gbFHS2();
                    }
                }) : AppUtilKt.z3luKc(new Function0() { // from class: G2.JQAVH
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.supclA(this.njNibPNp, maskedNumberRegex, mY3jR);
                    }
                }, new Function0() { // from class: G2.Lx1jI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VI3TfJlk.cn2fu(maskedNumberRegex, this, mY3jR);
                    }
                });
            default:
                return bzHsCEa(maskedNumberRegex, this, mY3jR);
        }
    }

    public final boolean sgCXktTD() {
        return this.rtsRj;
    }

    public final ChatUserType sgXstV() {
        String strZDWsfFRp = zDWsfFRp();
        if (strZDWsfFRp != null) {
            return ChatUserType.valueOf(strZDWsfFRp);
        }
        return null;
    }

    public final AAnYcst sxIF4R1() {
        return pGHyP(this.dUI84.getGetInfoSync());
    }

    public final void tV9jQB5(VI3TfJlk updatedUser) {
        String str;
        Boolean bool;
        Intrinsics.checkNotNullParameter(updatedUser, "updatedUser");
        MPCUserSyncStatus mPCUserSyncStatus = updatedUser.dUI84;
        MPCUserSyncStatus mPCUserSyncStatus2 = this.dUI84;
        this.ivfTYNl = updatedUser.ivfTYNl || Intrinsics.areEqual(N2.MY3jR.eszJ2B0a().mK94T().getUserId(), updatedUser.aXYSYCVY());
        String str2 = updatedUser.rjljd6i;
        if (str2 != null) {
            this.rjljd6i = str2;
        }
        String str3 = updatedUser.zPJpxWz;
        if (str3 != null) {
            this.zPJpxWz = str3;
        }
        if (mPCUserSyncStatus.getSendbirdSync() != null && mPCUserSyncStatus2.getSendbirdSync() != null) {
            MPCSyncInfo sendbirdSync = mPCUserSyncStatus.getSendbirdSync();
            long timeStamp = sendbirdSync != null ? sendbirdSync.getTimeStamp() : 0L;
            MPCSyncInfo sendbirdSync2 = mPCUserSyncStatus2.getSendbirdSync();
            if (timeStamp > (sendbirdSync2 != null ? sendbirdSync2.getTimeStamp() : 0L)) {
                wtGiK9b(updatedUser);
            }
        } else if (mPCUserSyncStatus.getSendbirdSync() != null) {
            wtGiK9b(updatedUser);
        }
        if (mPCUserSyncStatus.getMtSync() != null && mPCUserSyncStatus2.getMtSync() != null) {
            MPCSyncInfo mtSync = mPCUserSyncStatus.getMtSync();
            long timeStamp2 = mtSync != null ? mtSync.getTimeStamp() : 0L;
            MPCSyncInfo mtSync2 = mPCUserSyncStatus2.getMtSync();
            if (timeStamp2 > (mtSync2 != null ? mtSync2.getTimeStamp() : 0L)) {
                nyeBEo(updatedUser);
            }
        } else if (mPCUserSyncStatus.getMtSync() != null) {
            nyeBEo(updatedUser);
        }
        if (mPCUserSyncStatus.getGetInfoSync() != null && mPCUserSyncStatus2.getGetInfoSync() != null) {
            MPCSyncInfo getInfoSync = mPCUserSyncStatus.getGetInfoSync();
            long timeStamp3 = getInfoSync != null ? getInfoSync.getTimeStamp() : 0L;
            MPCSyncInfo getInfoSync2 = mPCUserSyncStatus2.getGetInfoSync();
            if (timeStamp3 > (getInfoSync2 != null ? getInfoSync2.getTimeStamp() : 0L)) {
                mK94T(updatedUser);
            }
        } else if (mPCUserSyncStatus.getGetInfoSync() != null) {
            mK94T(updatedUser);
        }
        Integer num = updatedUser.myMyVU;
        if (num != null) {
            this.myMyVU = num;
        }
        if (mPCUserSyncStatus.getGetPaymentInfoSync() != null && mPCUserSyncStatus2.getGetPaymentInfoSync() != null) {
            MPCSyncInfo getPaymentInfoSync = mPCUserSyncStatus.getGetPaymentInfoSync();
            long timeStamp4 = getPaymentInfoSync != null ? getPaymentInfoSync.getTimeStamp() : 0L;
            MPCSyncInfo getPaymentInfoSync2 = mPCUserSyncStatus2.getGetPaymentInfoSync();
            if (timeStamp4 > (getPaymentInfoSync2 != null ? getPaymentInfoSync2.getTimeStamp() : 0L)) {
                eTQUrp(updatedUser);
            }
        } else if (mPCUserSyncStatus.getGetPaymentInfoSync() != null) {
            eTQUrp(updatedUser);
        }
        if (this.jdF33N == null && (bool = updatedUser.jdF33N) != null) {
            this.jdF33N = bool;
        }
        DBUserEntry.VerifiedNameModel verifiedNameModel = updatedUser.qLLw0g;
        if (verifiedNameModel != null) {
            this.qLLw0g = verifiedNameModel;
        }
        DBUserEntry.PrimaryBankNameModel primaryBankNameModel = updatedUser.q1ORKN;
        if (primaryBankNameModel != null) {
            this.q1ORKN = primaryBankNameModel;
        }
        if (this.mK94T != null || (str = updatedUser.mK94T) == null) {
            return;
        }
        this.mK94T = str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    public final String u4hrVG5i(p672w2.U080F u080f) {
        String name;
        UserMetaData userMetaData = this.eImdmIyv;
        boolean z10 = false;
        if (userMetaData != null ? Intrinsics.areEqual(userMetaData.getIsNameMigrated(), Boolean.TRUE) : false) {
            name = this.oZ7qYn;
        } else if (com.paytm.android.chat.Bv3FS.yxejkub(this.qLLw0g)) {
            ChatPayeeUser chatPayeeUserF4bPf = f4bPf();
            if (chatPayeeUserF4bPf instanceof BankChatPayeeUser) {
                ChannelMetaData channelMetaDataPXVfQS = u080f.pXVfQS();
                if (channelMetaDataPXVfQS != null) {
                    name = channelMetaDataPXVfQS.getChannelName();
                } else {
                    name = null;
                }
            } else if (chatPayeeUserF4bPf instanceof VpaChatPayeeUser) {
                name = ((VpaChatPayeeUser) chatPayeeUserF4bPf).getName();
                if (name == null) {
                    name = this.oZ7qYn;
                }
            } else {
                name = null;
            }
        } else {
            DBUserEntry.VerifiedNameModel verifiedNameModel = this.qLLw0g;
            if (verifiedNameModel != null) {
                name = verifiedNameModel.getVerifiedName();
            } else {
                name = null;
            }
        }
        if (name != null && new Regex("\\+?\\d*").matches(name)) {
            z10 = true;
        }
        if (z10) {
            return null;
        }
        return com.paytm.android.chat.Bv3FS.gA0EO(name != null ? AppUtilKt.gbFHS2(name) : null);
    }

    public final void wtGiK9b(VI3TfJlk vI3TfJlk) {
        MPCSyncInfo mPCSyncInfo = new MPCSyncInfo("SENDBIRD", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), null, null, 12, null);
        this.dUI84.setSendbirdSync(mPCSyncInfo);
        this.osx7Pl0E = mPCSyncInfo;
        oZ7qYn(CPCSyncState.SYNCED);
        dUI84(vI3TfJlk.aXYSYCVY());
        this.oZ7qYn = vI3TfJlk.oZ7qYn;
        String str = vI3TfJlk.uTIfLNK0;
        if (str != null && str.length() != 0) {
            this.uTIfLNK0 = vI3TfJlk.uTIfLNK0;
        }
        this.uYRSwDm = String.valueOf(vI3TfJlk.uYRSwDm);
        this.yxejkub = vI3TfJlk.yxejkub;
        this.mTWLV = vI3TfJlk.mTWLV;
        this.rJCQt16 = vI3TfJlk.rJCQt16;
        this.jAM6dcNA = vI3TfJlk.jAM6dcNA;
        this.rtsRj = vI3TfJlk.rtsRj;
        this.oyaOvpOs = vI3TfJlk.oyaOvpOs;
        this.n84TFkA9 = vI3TfJlk.n84TFkA9;
        this.eImdmIyv = vI3TfJlk.eImdmIyv;
        this.gA0EO = String.valueOf(vI3TfJlk.gA0EO);
    }

    public final boolean xAepMXB(long j10) {
        MPCSyncInfo getInfoSync = this.dUI84.getGetInfoSync();
        if (getInfoSync == null) {
            return false;
        }
        long jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
        MPCSyncInfo mPCSyncInfo = new MPCSyncInfo("GETINFO", jEszJ2B0a, Long.valueOf(TimeUnit.SECONDS.toMillis(j10) + jEszJ2B0a), getInfoSync.getJsonString());
        MPCSyncInfo mPCSyncInfoCopy$default = MPCSyncInfo.copy$default(mPCSyncInfo, "PAYMENT_INFO", 0L, null, null, 14, null);
        this.dUI84.setGetInfoSync(mPCSyncInfo);
        this.dUI84.setGetPaymentInfoSync(mPCSyncInfoCopy$default);
        this.osx7Pl0E = new MPCSyncInfo(mPCSyncInfo.getSource(), mPCSyncInfo.getTimeStamp(), null, null, 12, null);
        return true;
    }

    public final com.paytm.android.chat.bean.jsonbean.U080F yRhi0ouT() {
        com.paytm.android.chat.bean.jsonbean.U080F u080f = this.fIz14cTt;
        if (u080f != null) {
            return u080f;
        }
        try {
            MPCSyncInfo getInfoSync = this.dUI84.getGetInfoSync();
            String jsonString = getInfoSync != null ? getInfoSync.getJsonString() : null;
            if (jsonString == null) {
                return null;
            }
            Object objFromJson = AppUtilKt.sMxPLer().fromJson(jsonString, (Class<Object>) com.paytm.android.chat.bean.jsonbean.U080F.class);
            this.fIz14cTt = (com.paytm.android.chat.bean.jsonbean.U080F) objFromJson;
            return (com.paytm.android.chat.bean.jsonbean.U080F) objFromJson;
        } catch (Exception unused) {
            return null;
        }
    }

    public final p643v2.MY3jR ydGaB1bU() {
        return this.z3luKc;
    }

    public final DBUserEntry.ChatPaymentMetadata z3luKc(ChatPayeeUser chatPayeeUser) {
        if (chatPayeeUser instanceof BankChatPayeeUser) {
            BankChatPayeeUser bankChatPayeeUser = (BankChatPayeeUser) chatPayeeUser;
            String accRefId = bankChatPayeeUser.getAccRefId();
            String bankLogoUrl = bankChatPayeeUser.getBankLogoUrl();
            String bankName = bankChatPayeeUser.getBankName();
            String ifsc = bankChatPayeeUser.getIfsc();
            String displayPicture = chatPayeeUser.getDisplayPicture();
            return new DBUserEntry.ChatPaymentMetadata(bankChatPayeeUser.getName(), bankName, accRefId, bankChatPayeeUser.getMobileNo(), null, null, null, null, bankLogoUrl, ifsc, chatPayeeUser.getDisplayName(), displayPicture, null, bankChatPayeeUser.getMaskedAccNo(), 4336, null);
        }
        if (chatPayeeUser instanceof CustomerChatPayeeUser) {
            CustomerChatPayeeUser customerChatPayeeUser = (CustomerChatPayeeUser) chatPayeeUser;
            return new DBUserEntry.ChatPaymentMetadata(customerChatPayeeUser.getName(), null, null, customerChatPayeeUser.getMobileNo(), null, null, null, null, null, null, null, null, null, null, 16374, null);
        }
        if (chatPayeeUser instanceof VpaChatPayeeUser) {
            VpaChatPayeeUser vpaChatPayeeUser = (VpaChatPayeeUser) chatPayeeUser;
            Boolean isVerifiedMerchant = vpaChatPayeeUser.getIsVerifiedMerchant();
            return new DBUserEntry.ChatPaymentMetadata(vpaChatPayeeUser.getName(), null, null, null, vpaChatPayeeUser.getMid(), vpaChatPayeeUser.getTxnCategory(), vpaChatPayeeUser.getVpa(), isVerifiedMerchant, null, null, chatPayeeUser.getDisplayName(), chatPayeeUser.getDisplayPicture(), null, null, 13070, null);
        }
        if (chatPayeeUser instanceof MobileNumberChatPayeeUser) {
            return new DBUserEntry.ChatPaymentMetadata(((MobileNumberChatPayeeUser) chatPayeeUser).getName(), null, null, null, null, null, null, null, null, null, chatPayeeUser.getDisplayName(), chatPayeeUser.getDisplayPicture(), null, null, 13310, null);
        }
        if (!(chatPayeeUser instanceof MerchantChatPayeeUser)) {
            throw new TypeNotPresentException(chatPayeeUser.getClass().getCanonicalName() + " type is not yet supported for construction", new Throwable());
        }
        return new DBUserEntry.ChatPaymentMetadata(((MerchantChatPayeeUser) chatPayeeUser).getName(), null, null, null, chatPayeeUser.getIdentifier(), null, null, null, null, null, chatPayeeUser.getDisplayName(), chatPayeeUser.getDisplayPicture(), null, null, 13294, null);
    }

    public final Db8eU7XV zgyCN88q() {
        com.paytm.android.chat.bean.jsonbean.U080F u080fYRhi0ouT = yRhi0ouT();
        if (u080fYRhi0ouT != null) {
            return u080fYRhi0ouT.getMetadata();
        }
        return null;
    }

    public VI3TfJlk(CPCSyncState cPCSyncState, String str, String str2, ChatUserType chatUserType, boolean z10, MPCSyncInfo mPCSyncInfo, MPCUserSyncStatus mPCUserSyncStatus, String str3, String str4, String str5, DBUserEntry.VerifiedNameModel verifiedNameModel, DBUserEntry.PrimaryBankNameModel primaryBankNameModel, String str6, String str7, Boolean bool, String str8, String str9, boolean z11, boolean z12, boolean z13, byte[] bArr, String str10, String str11, String str12, UserMetaData userMetaData, String str13, DBUserEntry.ChatPaymentMetadata chatPaymentMetadata, com.paytm.android.chat.contact.XbU7b xbU7b, Boolean bool2, Boolean bool3, String str14, UserRole userRole, p643v2.MY3jR mY3jR, Long l10, String str15, String str16, String str17, Integer num, ChannelMemberState channelMemberState, Long l11) {
        super(cPCSyncState, chatUserType != null ? chatUserType.name() : null, str2, str);
        this.ivfTYNl = z10;
        this.osx7Pl0E = mPCSyncInfo;
        this.dUI84 = mPCUserSyncStatus;
        this.oZ7qYn = str3;
        this.rjljd6i = str4;
        this.zPJpxWz = str5;
        this.qLLw0g = verifiedNameModel;
        this.q1ORKN = primaryBankNameModel;
        this.uTIfLNK0 = str6;
        this.uYRSwDm = str7;
        this.yxejkub = bool;
        this.mTWLV = str8;
        this.rJCQt16 = str9;
        this.jAM6dcNA = z11;
        this.rtsRj = z12;
        this.oyaOvpOs = z13;
        this.n84TFkA9 = bArr;
        this.bsO5Vo = str10;
        this.sMxPLer = str11;
        this.c1pvtY = str12;
        this.eImdmIyv = userMetaData;
        this.mK94T = str13;
        this.eTQUrp = chatPaymentMetadata;
        this.nyeBEo = xbU7b;
        this.wtGiK9b = bool2;
        this.jdF33N = bool3;
        this.gA0EO = str14;
        this.fk0tr = userRole;
        this.z3luKc = mY3jR;
        this.egsKh = l10;
        this.ceTXybVl = str15;
        this.d3penA = str16;
        this.f4bPf = str17;
        this.myMyVU = num;
        this.sgXstV = channelMemberState;
        this.ydGaB1bU = l11;
        this.aNB31q = (userMetaData != null ? userMetaData.getRegistrationStatus() : null) == RegistrationStatus.DELETED_ON_PAYTM;
    }
}
