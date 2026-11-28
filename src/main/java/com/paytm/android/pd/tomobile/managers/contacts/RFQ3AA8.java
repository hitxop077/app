package com.paytm.android.pd.tomobile.managers.contacts;

import com.paytm.android.pd.tomobile.GU39Hcg;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobile.entity.N1vNRFSd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements com.paytm.android.pd.tomobile.managers.contacts.AAnYcst {
    public final O3.RFQ3AA8 aXYSYCVY;
    public final UjGBKKw eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GU39Hcg.eszJ2B0a.dUI84(null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List<? extends IJRDataModel> list, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GU39Hcg.eszJ2B0a.oZ7qYn();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobile.managers.contacts.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1110RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<IJRDataModel> $contacts;
        final /* synthetic */ boolean $isContactPermissionGranted;
        final /* synthetic */ String $query;
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1110RFQ3AA8(String str, boolean z10, String str2, List<? extends IJRDataModel> list, Continuation<? super C1110RFQ3AA8> continuation) {
            super(2, continuation);
            this.$query = str;
            this.$isContactPermissionGranted = z10;
            this.$title = str2;
            this.$contacts = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1110RFQ3AA8(this.$query, this.$isContactPermissionGranted, this.$title, this.$contacts, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            Iterator it2;
            List list2;
            Iterator it3;
            String contactNickName;
            int i10;
            int i11;
            String mobileWithCountryCode;
            int i12;
            Integer numBoxInt;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (StringsKt.isBlank(this.$query) || !this.$isContactPermissionGranted) {
                return new com.paytm.android.pd.tomobile.managers.contacts.MY3jR.C1109MY3jR(this.$isContactPermissionGranted, this.$title);
            }
            ArrayList arrayList = new ArrayList();
            List<String> listSplit$default = StringsKt.split$default((CharSequence) this.$query, new String[]{" "}, false, 0, 6, (Object) null);
            List<IJRDataModel> list3 = this.$contacts;
            String str = this.$query;
            Iterator it4 = list3.iterator();
            while (it4.hasNext()) {
                IJRDataModel iJRDataModel = (IJRDataModel) it4.next();
                if (iJRDataModel instanceof ContactDetail) {
                    IJRDataModel iJRDataModelCopyNumberIndices = iJRDataModel;
                    int i13 = 0;
                    Integer numBoxInt2 = null;
                    Integer num = null;
                    for (String str2 : listSplit$default) {
                        ContactDetail contactDetail = (ContactDetail) iJRDataModel;
                        if (contactDetail.getContactType() != com.paytm.android.pd.tomobile.LNd998w.PHONEBOOK.getType()) {
                            list2 = listSplit$default;
                            it3 = it4;
                        } else {
                            String contactName = contactDetail.getContactName();
                            if ((contactName == null || !StringsKt.contains((CharSequence) contactName, (CharSequence) str2, true)) && ((contactNickName = contactDetail.getContactNickName()) == null || !StringsKt.contains((CharSequence) contactNickName, (CharSequence) str2, true))) {
                                String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                                if (primaryPhoneNumber != null) {
                                    list2 = listSplit$default;
                                    it3 = it4;
                                    i10 = 0;
                                    if (StringsKt.contains$default((CharSequence) primaryPhoneNumber, (CharSequence) str2, false, 2, (Object) null)) {
                                    }
                                } else {
                                    list2 = listSplit$default;
                                    it3 = it4;
                                }
                            } else {
                                list2 = listSplit$default;
                                it3 = it4;
                                i10 = 0;
                            }
                            if (numBoxInt2 != null) {
                                i11 = -1;
                                if (numBoxInt2.intValue() == -1) {
                                }
                                if (num != null || num.intValue() == i11) {
                                    mobileWithCountryCode = contactDetail.getMobileWithCountryCode();
                                    if (mobileWithCountryCode != null) {
                                        i12 = 1;
                                        numBoxInt = Boxing.boxInt(StringsKt.indexOf((CharSequence) mobileWithCountryCode, str, 0, true));
                                    } else {
                                        i12 = 1;
                                        numBoxInt = Boxing.boxInt(i11);
                                    }
                                    num = numBoxInt;
                                } else {
                                    i12 = 1;
                                }
                                i13 += i12;
                            } else {
                                i11 = -1;
                            }
                            String contactName2 = contactDetail.getContactName();
                            numBoxInt2 = contactName2 != null ? Boxing.boxInt(StringsKt.indexOf((CharSequence) contactName2, str, i10, true)) : Boxing.boxInt(i11);
                            if (num != null) {
                                mobileWithCountryCode = contactDetail.getMobileWithCountryCode();
                                if (mobileWithCountryCode != null) {
                                    i12 = 1;
                                    numBoxInt = Boxing.boxInt(StringsKt.indexOf((CharSequence) mobileWithCountryCode, str, 0, true));
                                } else {
                                    i12 = 1;
                                    numBoxInt = Boxing.boxInt(i11);
                                }
                                num = numBoxInt;
                            } else {
                                mobileWithCountryCode = contactDetail.getMobileWithCountryCode();
                                if (mobileWithCountryCode != null) {
                                    i12 = 1;
                                    numBoxInt = Boxing.boxInt(StringsKt.indexOf((CharSequence) mobileWithCountryCode, str, 0, true));
                                } else {
                                    i12 = 1;
                                    numBoxInt = Boxing.boxInt(i11);
                                }
                                num = numBoxInt;
                            }
                            i13 += i12;
                        }
                        if (i13 == list2.size()) {
                            if (numBoxInt2 != null && numBoxInt2.intValue() != -1 && str.length() > 0) {
                                iJRDataModelCopyNumberIndices = contactDetail.copyNameIndices(numBoxInt2.intValue(), numBoxInt2.intValue() + str.length());
                            }
                            if (num != null && num.intValue() != -1 && str.length() > 0) {
                                iJRDataModelCopyNumberIndices = contactDetail.copyNumberIndices(num.intValue(), num.intValue() + str.length());
                            }
                            arrayList.add(iJRDataModelCopyNumberIndices);
                        }
                        it4 = it3;
                        listSplit$default = list2;
                    }
                    list = listSplit$default;
                    it2 = it4;
                } else {
                    list = listSplit$default;
                    it2 = it4;
                    if (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.RFQ3AA8) {
                        arrayList.add(iJRDataModel);
                    }
                }
                it4 = it2;
                listSplit$default = list;
            }
            if (arrayList.isEmpty()) {
                return new com.paytm.android.pd.tomobile.managers.contacts.MY3jR.RFQ3AA8(true);
            }
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            n1vNRFSd.setTitle(this.$title);
            n1vNRFSd.setGroupId(3);
            Unit unit = Unit.INSTANCE;
            arrayList.add(0, n1vNRFSd);
            return new com.paytm.android.pd.tomobile.managers.contacts.MY3jR.AAnYcst(arrayList);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.tomobile.managers.contacts.MY3jR> continuation) {
            return ((C1110RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(UjGBKKw defaultDispatcher, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = defaultDispatcher;
        this.aXYSYCVY = communicator;
    }

    @Override // com.paytm.android.pd.tomobile.managers.contacts.AAnYcst
    public Object eszJ2B0a(String str, boolean z10, List list, String str2, Continuation continuation) {
        return HicDZW.dUI84(this.eszJ2B0a, new C1110RFQ3AA8(str, z10, str2, list, null), continuation);
    }

    @Override // com.paytm.android.pd.tomobile.managers.contacts.AAnYcst
    public kotlinx.coroutines.flow.HicDZW yxejkub(Integer num) {
        return Lx1jI.rrOpSI(Lx1jI.hOK23P5(this.aXYSYCVY.yxejkub(num), new MY3jR(null)), new AAnYcst(null));
    }
}
