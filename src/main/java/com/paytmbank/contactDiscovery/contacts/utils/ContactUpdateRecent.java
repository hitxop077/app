package com.paytmbank.contactDiscovery.contacts.utils;

import android.content.Context;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.common.model.RecentPayeeDetailsRequest;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import com.paytmbank.walletnew.walletforMT.WalletAPIManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import p072c8.ArqY6z;
import p072c8.PxxW8Q1;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0087@¢\u0006\u0002\u0010\u000eJ.\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00122\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012¨\u0006\u0014"}, d2 = {"Lcom/paytmbank/contactDiscovery/contacts/utils/ContactUpdateRecent;", "", "<init>", "()V", "updateRecent", "", "context", "Landroid/content/Context;", "name", "", "amount", "phoneNumber", SFMiYa.KEY_CONTACT_IMAGEURL, "timeStamp", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUniqueContact", "Ljava/util/ArrayList;", "Lcom/paytmbank/walletnew/utilitycommon/common/model/RecentPayeeDetailsRequest;", "Lkotlin/collections/ArrayList;", "recentData", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactUpdateRecent {
    public static final ContactUpdateRecent INSTANCE = new ContactUpdateRecent();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f1834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f1835b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f1836c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f1838e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1840g;

        public MY3jR(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1838e = obj;
            this.f1840g |= Integer.MIN_VALUE;
            return ContactUpdateRecent.this.updateRecent(null, null, null, null, null, null, this);
        }
    }

    private ContactUpdateRecent() {
    }

    public final ArrayList<RecentPayeeDetailsRequest> getUniqueContact(ArrayList<RecentPayeeDetailsRequest> recentData) {
        Long longOrNull;
        Long longOrNull2;
        Object obj;
        Intrinsics.checkNotNullParameter(recentData, "recentData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = recentData.size();
        int i10 = 0;
        while (i10 < size) {
            RecentPayeeDetailsRequest recentPayeeDetailsRequest = recentData.get(i10);
            i10++;
            String phoneNumber = recentPayeeDetailsRequest.getPhoneNumber();
            Object arrayList = linkedHashMap.get(phoneNumber);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(phoneNumber, arrayList);
            }
            ((List) arrayList).add(recentPayeeDetailsRequest);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((Iterable) ((Map.Entry) it2.next()).getValue()).iterator();
            if (it3.hasNext()) {
                Object next = it3.next();
                if (it3.hasNext()) {
                    String timestamp = ((RecentPayeeDetailsRequest) next).getTimestamp();
                    long jLongValue = (timestamp == null || (longOrNull2 = StringsKt.toLongOrNull(timestamp)) == null) ? 0L : longOrNull2.longValue();
                    do {
                        Object next2 = it3.next();
                        String timestamp2 = ((RecentPayeeDetailsRequest) next2).getTimestamp();
                        long jLongValue2 = (timestamp2 == null || (longOrNull = StringsKt.toLongOrNull(timestamp2)) == null) ? 0L : longOrNull.longValue();
                        if (jLongValue < jLongValue2) {
                            next = next2;
                            jLongValue = jLongValue2;
                        }
                    } while (it3.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            RecentPayeeDetailsRequest recentPayeeDetailsRequest2 = (RecentPayeeDetailsRequest) obj;
            if (recentPayeeDetailsRequest2 != null) {
                arrayList2.add(recentPayeeDetailsRequest2);
            }
        }
        return (ArrayList) CollectionsKt.toCollection(arrayList2, new ArrayList());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object updateRecent(Context context, String str, String str2, String str3, String str4, String str5, Continuation<? super Unit> continuation) {
        MY3jR mY3jR;
        ContactUpdateRecent contactUpdateRecent;
        Context context2;
        int i10;
        RecentPayeeDetailsRequest recentPayeeDetailsRequest;
        ArrayList<RecentPayeeDetailsRequest> arrayList;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i11 = mY3jR.f1840g;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                mY3jR.f1840g = i11 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.f1838e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = mY3jR.f1840g;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
            int integerFromGTM = contactDiscoveryCommunicator != null ? contactDiscoveryCommunicator.getIntegerFromGTM("maxRecentUpdateRequestP2P", 50) : 50;
            RecentPayeeDetailsRequest recentPayeeDetailsRequest2 = new RecentPayeeDetailsRequest(str, str3, str2, str5);
            HicDZW hicDZWA = PBContactDatabase.INSTANCE.eLbhX59K(context).mK94T().a();
            mY3jR.f1834a = this;
            mY3jR.f1835b = context;
            mY3jR.f1836c = recentPayeeDetailsRequest2;
            mY3jR.f1837d = integerFromGTM;
            mY3jR.f1840g = 1;
            Object objMK94T = Lx1jI.mK94T(hicDZWA, mY3jR);
            if (objMK94T == coroutine_suspended) {
                return coroutine_suspended;
            }
            contactUpdateRecent = this;
            context2 = context;
            i10 = integerFromGTM;
            obj = objMK94T;
            recentPayeeDetailsRequest = recentPayeeDetailsRequest2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = mY3jR.f1837d;
            recentPayeeDetailsRequest = (RecentPayeeDetailsRequest) mY3jR.f1836c;
            context2 = (Context) mY3jR.f1835b;
            contactUpdateRecent = (ContactUpdateRecent) mY3jR.f1834a;
            ResultKt.throwOnFailure(obj);
        }
        List<ArqY6z> list = (List) obj;
        if (list != null) {
            arrayList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ArqY6z arqY6z : list) {
                arrayList.add(new RecentPayeeDetailsRequest(arqY6z.e(), arqY6z.d(), arqY6z.a(), arqY6z.f()));
            }
        } else {
            arrayList = null;
        }
        Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type java.util.ArrayList<com.paytmbank.walletnew.utilitycommon.common.model.RecentPayeeDetailsRequest>");
        if (arrayList.size() > i10) {
            arrayList.set(0, recentPayeeDetailsRequest);
        } else {
            Boxing.boxBoolean(arrayList.add(recentPayeeDetailsRequest));
        }
        WalletAPIManager.INSTANCE.updateUserTransactionHistoryForContactV3(context2, contactUpdateRecent.getUniqueContact(arrayList), "p2p", new AAnYcst(context2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements WalletMTCallBack {
        public final /* synthetic */ Context eszJ2B0a;

        public AAnYcst(Context context) {
            this.eszJ2B0a = context;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
            if (contactInterfaceAXYSYCVY != null) {
                contactInterfaceAXYSYCVY.sendHawkeyeCustomMessage(this.eszJ2B0a, "error_ContactUpdateRecent", "recent_payment", String.valueOf(pBNetworkCustomError), PBCommonNetworkCall.VerticalId.PB_CONTACT_DISCOVERY);
            }
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        }
    }
}
