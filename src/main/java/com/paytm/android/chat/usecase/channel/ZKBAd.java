package com.paytm.android.chat.usecase.channel;

import com.paytm.android.chat.bean.RegistrationStatus;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.MenuItem;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.moneytransfer.BankingInfo;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p217h2.Db8eU7XV;
import p217h2.InviteUserToGroupViaLinkConfig;
import p217h2.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ZKBAd {
    public final com.paytm.android.chat.viewmodels.XbU7b aXYSYCVY;
    public final p126e3.LNd998w eLbhX59K;
    public final com.paytm.android.chat.contact.GU39Hcg eszJ2B0a;
    public final com.paytm.android.chat.utils.GMtmhHQ ivfTYNl;
    public final com.paytm.android.chat.usecase.messaging.MY3jR osx7Pl0E;
    public final com.paytm.android.chat.data.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PayButtonView.Type.values().length];
            try {
                iArr[PayButtonView.Type.PAY_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayButtonView.Type.EBD_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PayButtonView.Type.SELF_TRANSFER_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[UserType.values().length];
            try {
                iArr2[UserType.CUSTOMER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[UserType.BANK.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[UserType.VPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[UserType.VPAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[UserType.MERCHANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[UserType.CHANNEL.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[UserType.STORE.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public ZKBAd(com.paytm.android.chat.contact.GU39Hcg contactManager, com.paytm.android.chat.viewmodels.XbU7b profileUIConfig, p126e3.LNd998w utilityUseCase, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.utils.GMtmhHQ pssButtonState, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase) {
        Intrinsics.checkNotNullParameter(contactManager, "contactManager");
        Intrinsics.checkNotNullParameter(profileUIConfig, "profileUIConfig");
        Intrinsics.checkNotNullParameter(utilityUseCase, "utilityUseCase");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(pssButtonState, "pssButtonState");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        this.eszJ2B0a = contactManager;
        this.aXYSYCVY = profileUIConfig;
        this.eLbhX59K = utilityUseCase;
        this.zDWsfFRp = configStore;
        this.ivfTYNl = pssButtonState;
        this.osx7Pl0E = daakRolloutUseCase;
    }

    public static /* synthetic */ Object ivfTYNl(ZKBAd zKBAd, p672w2.U080F u080f, Y2.O5Z56VT6 o5z56vt6, Pair pair, com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return zKBAd.zDWsfFRp(u080f, o5z56vt6, pair, rfq3aa8, z10, continuation);
    }

    public final boolean aXYSYCVY(boolean z10, MenuItem menuItem, boolean z11) {
        return (!z10 || menuItem == null || z11) ? false : true;
    }

    public final Y2.N1vNRFSd dUI84(UserType userType, p217h2.VVpVRy vVpVRy, boolean z10, Y2.O5Z56VT6 o5z56vt6) {
        String ifscCode;
        String accountNumber;
        Y2.N1vNRFSd n1vNRFSdELbhX59K = o5z56vt6.eLbhX59K();
        if (n1vNRFSdELbhX59K == null) {
            n1vNRFSdELbhX59K = Y2.N1vNRFSd.ivfTYNl.eszJ2B0a();
        }
        Y2.N1vNRFSd n1vNRFSd = n1vNRFSdELbhX59K;
        if (userType != UserType.BANK || !yxejkub(vVpVRy) || !z10) {
            return null;
        }
        String str = (vVpVRy == null || (accountNumber = vVpVRy.getAccountNumber()) == null) ? "" : accountNumber;
        String str2 = (vVpVRy == null || (ifscCode = vVpVRy.getIfscCode()) == null) ? "" : ifscCode;
        Boolean copyFeatureEnable = this.aXYSYCVY.eszJ2B0a().getCopyFeatureEnable();
        return Y2.N1vNRFSd.eLbhX59K(n1vNRFSd, str, str2, copyFeatureEnable != null ? copyFeatureEnable.booleanValue() : false, false, 8, null);
    }

    public final boolean eLbhX59K(boolean z10, boolean z11, UserType userType, boolean z12, String str) {
        return (z12 || z10 || z11 || CollectionsKt.listOf((Object[]) new UserType[]{UserType.VPAM, UserType.BANK, UserType.VPA}).contains(userType) || Intrinsics.areEqual("p2c::self_transfer", str)) ? false : true;
    }

    public final boolean eszJ2B0a(boolean z10, int i10) {
        return z10 && (this.aXYSYCVY.aXYSYCVY() - i10 > 0);
    }

    public final String jAM6dcNA(p672w2.U080F u080f) {
        String vpa;
        ChatPayeeUser chatPayeeUserEszJ2B0a = x2.XbU7b.MY3jR.eszJ2B0a(u080f.oG3PNj(), null, 1, null);
        VpaChatPayeeUser vpaChatPayeeUser = chatPayeeUserEszJ2B0a instanceof VpaChatPayeeUser ? (VpaChatPayeeUser) chatPayeeUserEszJ2B0a : null;
        if (vpaChatPayeeUser != null && (vpa = vpaChatPayeeUser.getVpa()) != null) {
            if (StringsKt.isBlank(vpa)) {
                vpa = null;
            }
            if (vpa != null) {
                return vpa;
            }
        }
        String strEszJ2B0a = x2.N1vNRFSd.MY3jR.eszJ2B0a(u080f.oG3PNj(), null, 1, null);
        if (strEszJ2B0a != null) {
            if (StringsKt.isBlank(strEszJ2B0a)) {
                strEszJ2B0a = null;
            }
            if (strEszJ2B0a != null) {
                return AppUtilKt.qLLw0g(strEszJ2B0a);
            }
        }
        return null;
    }

    public final Pair mTWLV(boolean z10, boolean z11, boolean z12) {
        PayButtonView.Type typeQ1ORKN = this.ivfTYNl.q1ORKN();
        int i10 = MY3jR.eszJ2B0a[typeQ1ORKN.ordinal()];
        boolean z13 = false;
        if (i10 == 1 || i10 == 2) {
            if (!z10 && !z11 && !z12) {
                z13 = true;
            }
            return new Pair(Boolean.valueOf(z13), typeQ1ORKN);
        }
        if (i10 != 3) {
            return new Pair(Boolean.FALSE, PayButtonView.Type.NONE);
        }
        if (!z10 && !z12) {
            z13 = true;
        }
        return new Pair(Boolean.valueOf(z13), typeQ1ORKN);
    }

    public final boolean oZ7qYn(String str) {
        List<String> customTypes;
        return (Intrinsics.areEqual(this.aXYSYCVY.eLbhX59K().getBusinessTag(), Boolean.FALSE) || (customTypes = this.aXYSYCVY.eLbhX59K().getCustomTypes()) == null || !customTypes.contains(str)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    public final Object osx7Pl0E(p672w2.U080F u080f, Y2.O5Z56VT6 o5z56vt6, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, SubTitleDetails subTitleDetails, p217h2.VVpVRy vVpVRy, List list, Pair pair, com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8, boolean z10, Continuation continuation) {
        boolean z11;
        boolean z12;
        String strAB0u11;
        MenuItem menuItemETQUrp;
        boolean z13;
        String str;
        String str2;
        String strZPJpxWz;
        String strOZ7qYn;
        List<MenuItem> listEmptyList;
        Db8eU7XV db8eU7XVZgyCN88q;
        BankingInfo bankingInfo;
        BankingInfo bankingInfo2;
        this.ivfTYNl.uTIfLNK0(u080f);
        p701x2.LNd998w lNd998wOG3PNj = u080f.oG3PNj();
        TPlO3 tPlO3IvfTYNl = x2.N1vNRFSd.MY3jR.ivfTYNl(lNd998wOG3PNj, null, 1, null);
        String strELbhX59K = u080f.egsKh().eLbhX59K();
        UserType userTypeOsx7Pl0E = x2.N1vNRFSd.MY3jR.osx7Pl0E(lNd998wOG3PNj, null, 1, null);
        boolean zGGesuy64 = u080f.gGesuy64();
        if (tPlO3IvfTYNl != null ? Intrinsics.areEqual(tPlO3IvfTYNl.f4bPf(), Boxing.boxBoolean(true)) : false) {
            z11 = true;
        } else {
            if ((tPlO3IvfTYNl != null ? tPlO3IvfTYNl.mK94T() : null) == RegistrationStatus.DELETED_ON_PAYTM) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        boolean zContains = CollectionsKt.listOf((Object[]) new String[]{"p2c::vertical", "p2c::mini_app", "p2c::mnotif"}).contains(strELbhX59K);
        if (((subTitleDetails == null || (bankingInfo2 = subTitleDetails.getBankingInfo()) == null) ? null : bankingInfo2.getReceiverUserState()) != null) {
            this.ivfTYNl.uYRSwDm((subTitleDetails == null || (bankingInfo = subTitleDetails.getBankingInfo()) == null) ? null : bankingInfo.getReceiverUserState());
            if (subTitleDetails.getBankingInfo().getReceiverUserState() == ReceiverUserState.DORMANT) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            this.ivfTYNl.uYRSwDm(o5z56vt6.osx7Pl0E());
            if (o5z56vt6.osx7Pl0E() == ReceiverUserState.DORMANT) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        this.osx7Pl0E.eszJ2B0a(u080f.fIz14cTt());
        Pair pairMTWLV = mTWLV(z11, zContains, o5z56vt6.uTIfLNK0());
        boolean zBooleanValue = ((Boolean) pairMTWLV.component1()).booleanValue();
        PayButtonView.Type type = (PayButtonView.Type) pairMTWLV.component2();
        boolean zOZ7qYn = oZ7qYn(strELbhX59K);
        if (mobileNumberChatPayeeUser == null) {
            strAB0u11 = u080f.aB0u11();
        } else {
            String name = mobileNumberChatPayeeUser.getName();
            if (name == null || StringsKt.isBlank(name)) {
                strAB0u11 = u080f.aB0u11();
            } else {
                strAB0u11 = mobileNumberChatPayeeUser.getName();
            }
        }
        String str3 = strAB0u11;
        String strRjljd6i = rjljd6i(zGGesuy64, lNd998wOG3PNj, this.aXYSYCVY.eLbhX59K());
        String strQ1ORKN = q1ORKN(u080f, mobileNumberChatPayeeUser, subTitleDetails, z10);
        if (zContains) {
            G2.VI3TfJlk vI3TfJlkGbFHS2 = u080f.gbFHS2();
            if (vI3TfJlkGbFHS2 == null || (db8eU7XVZgyCN88q = vI3TfJlkGbFHS2.zgyCN88q()) == null || (listEmptyList = db8eU7XVZgyCN88q.getMenuItems()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            menuItemETQUrp = AppUtilKt.eTQUrp(listEmptyList);
        } else {
            menuItemETQUrp = null;
        }
        boolean z14 = p218h3.MY3jR.eLbhX59K(u080f) && this.eszJ2B0a.zPJpxWz();
        boolean z15 = !zContains && uYRSwDm(userTypeOsx7Pl0E, tPlO3IvfTYNl, u080f.fIz14cTt(), this.aXYSYCVY.eLbhX59K());
        String str4 = "";
        if (z15) {
            String strUTIfLNK0 = uTIfLNK0(userTypeOsx7Pl0E, tPlO3IvfTYNl);
            boolean z16 = strUTIfLNK0.length() > 0;
            if (tPlO3IvfTYNl != null && (strOZ7qYn = tPlO3IvfTYNl.oZ7qYn()) != null) {
                str4 = strOZ7qYn;
            }
            str = strUTIfLNK0;
            str2 = str4;
            strZPJpxWz = zPJpxWz(userTypeOsx7Pl0E, tPlO3IvfTYNl, this.aXYSYCVY.eLbhX59K());
            z13 = z16;
        } else {
            z13 = z15;
            str = "";
            str2 = str;
            strZPJpxWz = str2;
        }
        boolean z17 = (zGGesuy64 || z12 || z11 || (!zContains && u080f.supclA() != PayButtonView.Type.PAY_BUTTON) || o5z56vt6.uTIfLNK0()) ? false : true;
        Y2.NUIvmoc nUIvmocIvfTYNl = o5z56vt6.ivfTYNl();
        String strE13FQ6 = u080f.e13FQ6();
        String strYeAakhkZ = p497q7.Lx1jI.yeAakhkZ(str3);
        Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
        String str5 = strQ1ORKN == null || StringsKt.isBlank(strQ1ORKN) ? null : strQ1ORKN;
        boolean zELbhX59K = eLbhX59K(zContains, zGGesuy64, userTypeOsx7Pl0E, z12, u080f.fIz14cTt());
        boolean zAXYSYCVY = aXYSYCVY(zContains, menuItemETQUrp, o5z56vt6.uTIfLNK0());
        UserType userType = UserType.BANK;
        Y2.NUIvmoc nUIvmocAXYSYCVY = Y2.NUIvmoc.aXYSYCVY(nUIvmocIvfTYNl, str3, strE13FQ6, strYeAakhkZ, zBooleanValue, strRjljd6i, str5, type, null, false, false, zOZ7qYn, false, zELbhX59K, zAXYSYCVY, menuItemETQUrp, z17, userTypeOsx7Pl0E == userType, 2944, null);
        Y2.ZKBAd zKBAdEszJ2B0a = o5z56vt6.q1ORKN().eszJ2B0a(z13, str, str2, strZPJpxWz, CollectionsKt.listOf((Object[]) new UserType[]{UserType.STORE, UserType.VPAM}).contains(userTypeOsx7Pl0E), userTypeOsx7Pl0E == userType);
        String strHOK23P5 = this.zDWsfFRp.hOK23P5();
        boolean z18 = ((strHOK23P5 == null || StringsKt.isBlank(strHOK23P5)) || zContains || Intrinsics.areEqual("p2c::self_transfer", u080f.fIz14cTt())) ? false : true;
        boolean z19 = !z11;
        Boolean enable = this.aXYSYCVY.eszJ2B0a().getEnable();
        boolean zBooleanValue2 = enable != null ? enable.booleanValue() : false;
        Y2.O5Z56VT6 o5z56vt6EszJ2B0a = o5z56vt6.eszJ2B0a((15351 & 1) != 0 ? o5z56vt6.eszJ2B0a : false, (15351 & 2) != 0 ? o5z56vt6.aXYSYCVY : false, (15351 & 4) != 0 ? o5z56vt6.eLbhX59K : z14, (15351 & 8) != 0 ? o5z56vt6.zDWsfFRp : nUIvmocAXYSYCVY, (15351 & 16) != 0 ? o5z56vt6.ivfTYNl : zKBAdEszJ2B0a, (15351 & 32) != 0 ? o5z56vt6.osx7Pl0E : z18, (15351 & 64) != 0 ? o5z56vt6.dUI84 : false, (15351 & 128) != 0 ? o5z56vt6.oZ7qYn : null, (15351 & 256) != 0 ? o5z56vt6.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? o5z56vt6.zPJpxWz : z19, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? o5z56vt6.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? o5z56vt6.q1ORKN : dUI84(userTypeOsx7Pl0E, vVpVRy, zBooleanValue2, o5z56vt6), (15351 & 4096) != 0 ? o5z56vt6.uTIfLNK0 : false, (15351 & 8192) != 0 ? o5z56vt6.uYRSwDm : qLLw0g(list == null ? CollectionsKt.emptyList() : list, strELbhX59K, o5z56vt6, zBooleanValue2));
        return zGGesuy64 ? ivfTYNl(this, u080f, o5z56vt6EszJ2B0a, pair, rfq3aa8, false, continuation, 16, null) : o5z56vt6EszJ2B0a;
    }

    public final String q1ORKN(p672w2.U080F u080f, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, SubTitleDetails subTitleDetails, boolean z10) {
        if (u080f.gGesuy64()) {
            return null;
        }
        if (mobileNumberChatPayeeUser != null) {
            return AppUtilKt.qLLw0g(mobileNumberChatPayeeUser.getIdentifier());
        }
        if (rJCQt16(u080f)) {
            return null;
        }
        if (z10 && jAM6dcNA(u080f) != null) {
            return jAM6dcNA(u080f);
        }
        if (subTitleDetails instanceof SubTitleDetails.UpiId) {
            return AppUtilKt.wtGiK9b(((SubTitleDetails.UpiId) subTitleDetails).getId(), u080f.aB0u11());
        }
        return subTitleDetails instanceof SubTitleDetails.Vpa ? ((SubTitleDetails.Vpa) subTitleDetails).getVpa() : com.paytm.android.chat.Bv3FS.gA0EO(u080f.iQPti());
    }

    public final ComposeList qLLw0g(List list, String str, Y2.O5Z56VT6 o5z56vt6, boolean z10) {
        List list2;
        ComposeList composeListDUI84 = o5z56vt6.dUI84();
        if (composeListDUI84 != null && !composeListDUI84.isEmpty()) {
            return o5z56vt6.dUI84();
        }
        if (!z10 || !Intrinsics.areEqual("p2c::self_transfer", str) || (list2 = list) == null || list2.isEmpty()) {
            return null;
        }
        ComposeList.Companion companion = ComposeList.INSTANCE;
        List<p217h2.RkdvoZ> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (p217h2.RkdvoZ rkdvoZ : list3) {
            arrayList.add(new Y2.JmXmcSi(rkdvoZ.aXYSYCVY(), rkdvoZ.eLbhX59K(), rkdvoZ.zDWsfFRp(), rkdvoZ.eszJ2B0a()));
        }
        return companion.eszJ2B0a(arrayList);
    }

    public final boolean rJCQt16(p672w2.U080F u080f) {
        TPlO3 tPlO3IvfTYNl;
        return StringsKt.equals$default(u080f.fIz14cTt(), ChannelCustomType.Types.P2C.STORE, false, 2, null) && x2.N1vNRFSd.MY3jR.oZ7qYn(u080f.oG3PNj(), null, 1, null) && !(this.zDWsfFRp.bJd1xA() && ((u080f.gGesuy64() || (tPlO3IvfTYNl = x2.N1vNRFSd.MY3jR.ivfTYNl(u080f.oG3PNj(), null, 1, null)) == null) ? false : tPlO3IvfTYNl.eTQUrp()));
    }

    public final String rjljd6i(boolean z10, p701x2.LNd998w lNd998w, p217h2.ZKBAd zKBAd) {
        G2.VI3TfJlk vI3TfJlkZDWsfFRp;
        com.paytm.android.chat.bean.jsonbean.U080F u080fYRhi0ouT;
        String customerCreationText;
        if (z10 || !Intrinsics.areEqual(zKBAd.getJoinedOn(), Boolean.TRUE) || (vI3TfJlkZDWsfFRp = x2.N1vNRFSd.MY3jR.zDWsfFRp(lNd998w, null, 1, null)) == null || (u080fYRhi0ouT = vI3TfJlkZDWsfFRp.yRhi0ouT()) == null || (customerCreationText = u080fYRhi0ouT.getCustomerCreationText()) == null) {
            return null;
        }
        return com.paytm.android.chat.Bv3FS.gA0EO(customerCreationText);
    }

    public final String uTIfLNK0(UserType userType, TPlO3 tPlO3) {
        String strJdF33N;
        String strQLLw0g;
        String strJdF33N2;
        int i10 = MY3jR.aXYSYCVY[userType.ordinal()];
        if (i10 != 2) {
            if (i10 == 6 || i10 == 7) {
                return (tPlO3 == null || (strQLLw0g = tPlO3.qLLw0g()) == null) ? "" : strQLLw0g;
            }
            return (tPlO3 == null || (strJdF33N2 = tPlO3.jdF33N()) == null) ? "" : strJdF33N2;
        }
        if (tPlO3 != null && (strJdF33N = tPlO3.jdF33N()) != null) {
            return strJdF33N;
        }
        String strOyaOvpOs = tPlO3 != null ? tPlO3.oyaOvpOs() : null;
        return strOyaOvpOs == null ? "" : strOyaOvpOs;
    }

    public final boolean uYRSwDm(UserType userType, TPlO3 tPlO3, String str, p217h2.ZKBAd zKBAd) {
        switch (MY3jR.aXYSYCVY[userType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                if (Intrinsics.areEqual(zKBAd.getVerifiedName(), Boolean.TRUE)) {
                    String strJdF33N = tPlO3 != null ? tPlO3.jdF33N() : null;
                    if (strJdF33N != null && !StringsKt.isBlank(strJdF33N)) {
                        return true;
                    }
                }
                return false;
            case 6:
            case 7:
                return tPlO3 != null && tPlO3.gA0EO() && Intrinsics.areEqual(zKBAd.getBusinessName(), Boolean.TRUE) && !Intrinsics.areEqual("p2c::self_transfer", str);
            default:
                return false;
        }
    }

    public final boolean yxejkub(p217h2.VVpVRy vVpVRy) {
        String accountNumber;
        String ifscCode;
        return (vVpVRy == null || (accountNumber = vVpVRy.getAccountNumber()) == null || StringsKt.isBlank(accountNumber) || (ifscCode = vVpVRy.getIfscCode()) == null || StringsKt.isBlank(ifscCode)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:4:0x0006, B:7:0x0012, B:9:0x0028, B:14:0x004a, B:18:0x0057, B:22:0x006a, B:21:0x0063, B:6:0x000e), top: B:26:0x0006 }] */
    public final Object zDWsfFRp(p672w2.U080F u080f, Y2.O5Z56VT6 o5z56vt6, Pair pair, com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa8, boolean z10, Continuation continuation) {
        List listEmptyList;
        if (pair != null) {
            try {
                listEmptyList = (List) pair.getFirst();
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } catch (Throwable unused) {
                String unused2 = EY5bX.eszJ2B0a;
                return o5z56vt6;
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        InviteUserToGroupViaLinkConfig inviteUserToGroupViaLinkConfigCn2fu = this.zDWsfFRp.cn2fu();
        boolean z11 = true;
        boolean z12 = Intrinsics.areEqual(inviteUserToGroupViaLinkConfigCn2fu.getEnabled(), Boxing.boxBoolean(true)) && CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Integer[]{Boxing.boxInt(0), Boxing.boxInt(2)}), inviteUserToGroupViaLinkConfigCn2fu.getInviteOption());
        List list = listEmptyList;
        Y2.VVpVRy vVpVRyZDWsfFRp = o5z56vt6.zDWsfFRp();
        if (list.size() <= 5) {
            z11 = false;
        }
        List listTake = o5z56vt6.zDWsfFRp().dUI84() ? list : CollectionsKt.take(list, 5);
        com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa9 = com.paytm.android.chat.viewmodels.RFQ3AA8.Admin;
        com.paytm.android.chat.viewmodels.RFQ3AA8 rfq3aa10 = com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin;
        return o5z56vt6.eszJ2B0a((15351 & 1) != 0 ? o5z56vt6.eszJ2B0a : false, (15351 & 2) != 0 ? o5z56vt6.aXYSYCVY : false, (15351 & 4) != 0 ? o5z56vt6.eLbhX59K : false, (15351 & 8) != 0 ? o5z56vt6.zDWsfFRp : Y2.NUIvmoc.aXYSYCVY(o5z56vt6.ivfTYNl(), null, null, null, false, null, null, null, null, false, false, false, CollectionsKt.listOf((Object[]) new com.paytm.android.chat.viewmodels.RFQ3AA8[]{rfq3aa9, rfq3aa10}).contains(rfq3aa8), false, false, null, false, false, 129015, null), (15351 & 16) != 0 ? o5z56vt6.ivfTYNl : null, (15351 & 32) != 0 ? o5z56vt6.osx7Pl0E : false, (15351 & 64) != 0 ? o5z56vt6.dUI84 : true, (15351 & 128) != 0 ? o5z56vt6.oZ7qYn : vVpVRyZDWsfFRp.eszJ2B0a(z11, z12, rfq3aa8, listTake, o5z56vt6.zDWsfFRp().dUI84(), eszJ2B0a(CollectionsKt.listOf((Object[]) new com.paytm.android.chat.viewmodels.RFQ3AA8[]{rfq3aa9, rfq3aa10}).contains(rfq3aa8), list.size()), list.size()), (15351 & 256) != 0 ? o5z56vt6.rjljd6i : false, (15351 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? o5z56vt6.zPJpxWz : false, (15351 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? o5z56vt6.qLLw0g : null, (15351 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? o5z56vt6.q1ORKN : null, (15351 & 4096) != 0 ? o5z56vt6.uTIfLNK0 : false, (15351 & 8192) != 0 ? o5z56vt6.uYRSwDm : null);
    }

    public final String zPJpxWz(UserType userType, TPlO3 tPlO3, p217h2.ZKBAd zKBAd) {
        String strC1pvtY;
        if (Intrinsics.areEqual(zKBAd.getLinkedBank(), Boolean.TRUE)) {
            return (tPlO3 == null || (strC1pvtY = tPlO3.c1pvtY()) == null) ? "" : strC1pvtY;
        }
        UserType.Companion companion = UserType.INSTANCE;
        return "";
    }
}
