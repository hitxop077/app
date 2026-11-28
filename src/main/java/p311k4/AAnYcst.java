package p311k4;

import H3.MY3jR;
import I3.Lx1jI;
import O3.RFQ3AA8;
import com.paytm.android.pd.tomobile.W7Cnq5;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobile.entity.GU39Hcg;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements MY3jR {
    public final RFQ3AA8 aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public AAnYcst(MY3jR configStore, RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = configStore;
        this.aXYSYCVY = communicator;
    }

    public final String aXYSYCVY(String str, boolean z10) {
        String string;
        boolean z11 = str != null && StringsKt.startsWith$default(str, XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null);
        boolean z12 = str != null && StringsKt.startsWith$default(str, "+91", false, 2, (Object) null);
        if (str != null && !W7Cnq5.uTIfLNK0(str)) {
            return str;
        }
        if (!z11 && z10) {
            if (str == null) {
                return "";
            }
            return "+91 " + str;
        }
        if (!z12 || z10) {
            return str == null ? "" : str;
        }
        if (str != null) {
            String strSubstring = str.substring(3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring != null && (string = StringsKt.trim((CharSequence) strSubstring).toString()) != null) {
                return string;
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ed  */
    public final ContactDetail eLbhX59K(p219h4.RFQ3AA8 rfq3aa8, String str) {
        String strEszJ2B0a;
        ReceiverUserState receiverUserState;
        String cmId;
        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
        String strAXYSYCVY = aXYSYCVY(rfq3aa8.getSubText(), this.eszJ2B0a.sVizei());
        contactDetail.setContactName(rfq3aa8.getTitle());
        contactDetail.setDisplayName(rfq3aa8.getTitle());
        contactDetail.setBankingName(rfq3aa8.getVerifiedName());
        contactDetail.setContactDisplayDetail(strAXYSYCVY);
        contactDetail.setSubText2(rfq3aa8.getSubText2());
        contactDetail.setInstrumentImageUrl(rfq3aa8.getSubTextLogoUrl());
        contactDetail.setDisplayImageUrl(rfq3aa8.getProfileLogoUrl());
        String mobileNo = rfq3aa8.getMobileNo();
        if (mobileNo != null) {
            contactDetail.setPrimaryPhoneNumber(mobileNo);
            if (str.length() == 10) {
                contactDetail.setEnteredMobileNo(Boolean.TRUE);
            }
        }
        if (rfq3aa8.getCmId() != null && (cmId = rfq3aa8.getCmId()) != null && cmId.length() == 10) {
            contactDetail.setPrimaryPhoneNumber(rfq3aa8.getCmId());
        }
        String displayName = contactDetail.getDisplayName();
        if (displayName == null || (strEszJ2B0a = Yc.W7Cnq5.eszJ2B0a(displayName)) == null) {
            strEszJ2B0a = "#56CCDE";
        }
        contactDetail.setDisplayProfileHex(strEszJ2B0a);
        contactDetail.setInputStringCheck(str);
        contactDetail.setVpa(rfq3aa8.getVpa());
        contactDetail.setCmId(rfq3aa8.getCmId());
        contactDetail.setIfsc(rfq3aa8.getIfsc());
        contactDetail.setReceiverType(rfq3aa8.getReceiverType());
        String receiverUserState2 = rfq3aa8.getReceiverUserState();
        if (receiverUserState2 == null) {
            receiverUserState = null;
        } else {
            int iHashCode = receiverUserState2.hashCode();
            if (iHashCode != 49) {
                if (iHashCode != 50) {
                    if (iHashCode == 52 && receiverUserState2.equals("4")) {
                        receiverUserState = ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER;
                    } else {
                        receiverUserState = null;
                    }
                } else if (receiverUserState2.equals("2")) {
                    receiverUserState = ReceiverUserState.DORMANT;
                } else {
                    receiverUserState = null;
                }
            } else if (receiverUserState2.equals("1")) {
                receiverUserState = ReceiverUserState.WALLET;
            } else {
                receiverUserState = null;
            }
        }
        contactDetail.setReceiverUserState(receiverUserState);
        Lx1jI lx1jIOG3PNj = this.eszJ2B0a.oG3PNj();
        if (StringsKt.equals(p219h4.RFQ3AA8.TYPE_PERSON, rfq3aa8.getReceiverType(), true)) {
            contactDetail.setCustomerId(rfq3aa8.getCustId());
            String receiverUserState3 = rfq3aa8.getReceiverUserState();
            contactDetail.setShowVerifiedTick((Intrinsics.areEqual(receiverUserState3, "1") || Intrinsics.areEqual(receiverUserState3, "2")) ? Boolean.FALSE : lx1jIOG3PNj.getMapperVerifiedTick());
            return contactDetail;
        }
        if (StringsKt.equals("MERCHANT", rfq3aa8.getReceiverType(), true)) {
            contactDetail.setMerchantId(rfq3aa8.getMerchantId());
            contactDetail.setShowBusinessTag(lx1jIOG3PNj.getMapperBusinessTag());
            contactDetail.setShowVerifiedTick(Boolean.valueOf(rfq3aa8.getVerifiedName() != null && Intrinsics.areEqual(lx1jIOG3PNj.getEnableVNTickForMerchant(), Boolean.TRUE)));
        }
        return contactDetail;
    }

    @Override // p311k4.MY3jR
    public GU39Hcg eszJ2B0a(String searchQuery, Pair data) {
        List<p219h4.RFQ3AA8> receiverMobileMapperResponse;
        boolean z10;
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = null;
        if (!Intrinsics.areEqual(data.getFirst(), searchQuery) || ((receiverMobileMapperResponse = ((p219h4.MY3jR) data.getSecond()).getReceiverMobileMapperResponse()) != null && receiverMobileMapperResponse.isEmpty())) {
            return null;
        }
        p219h4.MY3jR mY3jR = (p219h4.MY3jR) data.getSecond();
        List<p219h4.RFQ3AA8> receiverMobileMapperResponse2 = mY3jR.getReceiverMobileMapperResponse();
        boolean z11 = false;
        boolean z12 = receiverMobileMapperResponse2 != null && receiverMobileMapperResponse2.size() == 1;
        List<p219h4.RFQ3AA8> receiverMobileMapperResponse3 = mY3jR.getReceiverMobileMapperResponse();
        if (receiverMobileMapperResponse3 != null) {
            List<p219h4.RFQ3AA8> list = receiverMobileMapperResponse3;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            z10 = false;
            for (p219h4.RFQ3AA8 rfq3aa8 : list) {
                if (StringsKt.equals(p219h4.RFQ3AA8.TYPE_PERSON, rfq3aa8.getReceiverType(), true)) {
                    z11 = true;
                } else if (StringsKt.equals("MERCHANT", rfq3aa8.getReceiverType(), true)) {
                    z10 = true;
                }
                arrayList.add(eLbhX59K(rfq3aa8, searchQuery));
            }
        } else {
            z10 = false;
        }
        return new GU39Hcg(arrayList, z12, z11, z10);
    }
}
