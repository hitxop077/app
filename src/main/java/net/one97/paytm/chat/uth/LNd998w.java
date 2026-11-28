package net.one97.paytm.chat.uth;

import androidx.compose.foundation.text.NUIvmoc;
import androidx.paging.CWlPQz9u;
import androidx.paging.Kuh1mAB7;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.messages.HicDZW;
import com.paytm.android.chat.data.models.messages.MessagePaymentStatus;
import com.paytm.android.chat.data.models.messages.W7Cnq5;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.android.chat.utils.GU39Hcg;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.JQAVH;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import p141ei.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public final com.paytm.android.chat.AAnYcst aXYSYCVY;
    public final p126e3.LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $customType;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$customType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = LNd998w.this.new AAnYcst(this.$customType, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p141ei.N1vNRFSd n1vNRFSd, Continuation<? super HicDZW.AAnYcst> continuation) {
            return ((AAnYcst) create(n1vNRFSd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return LNd998w.this.zPJpxWz((p141ei.N1vNRFSd) this.L$0, this.$customType);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        /* JADX INFO: renamed from: net.one97.paytm.chat.uth.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1601MY3jR implements JQAVH {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ JQAVH njNibPNp;
            public final /* synthetic */ LNd998w vo5p9AUA;

            /* JADX INFO: renamed from: net.one97.paytm.chat.uth.LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1602MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1602MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1601MY3jR.this.emit(null, this);
                }
            }

            public C1601MY3jR(JQAVH jqavh, LNd998w lNd998w, String str) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = lNd998w;
                this.gmzPK = str;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1602MY3jR c1602MY3jR;
                if (continuation instanceof C1602MY3jR) {
                    c1602MY3jR = (C1602MY3jR) continuation;
                    int i10 = c1602MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1602MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1602MY3jR = new C1602MY3jR(continuation);
                    }
                } else {
                    c1602MY3jR = new C1602MY3jR(continuation);
                }
                Object obj2 = c1602MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1602MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    JQAVH jqavh = this.njNibPNp;
                    CWlPQz9u cWlPQz9uEszJ2B0a = Kuh1mAB7.eszJ2B0a(Kuh1mAB7.zDWsfFRp((CWlPQz9u) obj, this.vo5p9AUA.new AAnYcst(this.gmzPK, null)), new RFQ3AA8(null));
                    c1602MY3jR.label = 1;
                    if (jqavh.emit(cWlPQz9uEszJ2B0a, c1602MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, LNd998w lNd998w, String str) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = lNd998w;
            this.gmzPK = str;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C1601MY3jR(jqavh, this.vo5p9AUA, this.gmzPK), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(HicDZW.AAnYcst aAnYcst, Continuation<? super Boolean> continuation) {
            return ((RFQ3AA8) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!(((HicDZW.AAnYcst) this.L$0).zDWsfFRp() instanceof W7Cnq5.JmXmcSi));
        }
    }

    public LNd998w(p126e3.LNd998w utility, com.paytm.android.chat.AAnYcst communicator) {
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = utility;
        this.aXYSYCVY = communicator;
    }

    public static final String dUI84(String str, String str2, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (Intrinsics.areEqual(it2, "from_url")) {
            return str;
        }
        if (Intrinsics.areEqual(it2, "to_url")) {
            return str2;
        }
        return null;
    }

    public static final String oZ7qYn(String str, String str2, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (Intrinsics.areEqual(it2, "from_url")) {
            return str;
        }
        if (Intrinsics.areEqual(it2, "to_url")) {
            return str2;
        }
        return null;
    }

    public static final String qLLw0g(p141ei.N1vNRFSd n1vNRFSd) {
        return N1vNRFSd.eszJ2B0a.eszJ2B0a(String.valueOf(n1vNRFSd.eszJ2B0a()));
    }

    public final Pair ivfTYNl(String str, Function1 function1) {
        List<String> listOZ7qYn = GU39Hcg.oZ7qYn(str, "\\{\\{(.*?)\\}\\}");
        ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOZ7qYn, 10));
        for (String str2 : listOZ7qYn) {
            arrayList.add(new Pair(StringsKt.replace$default(GU39Hcg.rjljd6i(str2), "\\", "", false, 4, (Object) null), (String) function1.invoke(str2)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Pair pair : arrayList) {
            Pair pair2 = TuplesKt.to(pair.getFirst(), pair.getSecond());
            linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
        }
        int i10 = 0;
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
        for (Object obj : listSplit$default) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) obj;
            String str4 = (String) linkedHashMap.get(str3);
            if (str4 == null) {
                mY3jR.zPJpxWz(str3);
            } else if (!StringsKt.isBlank(str4)) {
                NUIvmoc.eszJ2B0a(mY3jR, str3, "[logo]");
            }
            if (i10 != CollectionsKt.getLastIndex(listSplit$default)) {
                mY3jR.zPJpxWz(" ");
            }
            i10 = i11;
        }
        androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = mY3jR.rJCQt16();
        ComposeList.Companion companion = ComposeList.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair3 : arrayList) {
            String str5 = (String) pair3.getSecond();
            C2.N1vNRFSd n1vNRFSd = str5 != null ? new C2.N1vNRFSd((String) pair3.getFirst(), str5) : null;
            if (n1vNRFSd != null) {
                arrayList2.add(n1vNRFSd);
            }
        }
        return new Pair(lNd998wRJCQt16, companion.eszJ2B0a(arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:72:0x0130  */
    /* JADX WARN: Code duplicated, block: B:73:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0140  */
    /* JADX WARN: Code duplicated, block: B:81:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0164  */
    /* JADX WARN: Code duplicated, block: B:85:0x016e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0178  */
    /* JADX WARN: Code duplicated, block: B:87:0x0182  */
    /* JADX WARN: Code duplicated, block: B:88:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0186  */
    /* JADX WARN: Code duplicated, block: B:90:0x0190  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Pair osx7Pl0E(p141ei.N1vNRFSd n1vNRFSd, String str) {
        String string;
        p141ei.MY3jR mY3jREszJ2B0a;
        XbU7b xbU7b;
        ArrayList arrayList = new ArrayList();
        Integer numOZ7qYn = n1vNRFSd.oZ7qYn();
        char c10 = 2;
        boolean z10 = numOZ7qYn != null && 2 == numOZ7qYn.intValue();
        Integer numZDWsfFRp = n1vNRFSd.zDWsfFRp();
        if (numZDWsfFRp != null && numZDWsfFRp.intValue() == 1) {
            c10 = 1;
        } else if (numZDWsfFRp != null && numZDWsfFRp.intValue() == 2) {
            c10 = 0;
        } else if (numZDWsfFRp != null) {
            numZDWsfFRp.intValue();
        }
        List listRjljd6i = n1vNRFSd.rjljd6i();
        final String strEszJ2B0a = (listRjljd6i == null || (xbU7b = (XbU7b) CollectionsKt.firstOrNull(listRjljd6i)) == null) ? null : xbU7b.eszJ2B0a();
        p141ei.AAnYcst aAnYcstELbhX59K = n1vNRFSd.eLbhX59K();
        final String strEszJ2B0a2 = (aAnYcstELbhX59K == null || (mY3jREszJ2B0a = aAnYcstELbhX59K.eszJ2B0a()) == null) ? null : mY3jREszJ2B0a.eszJ2B0a();
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        switch (str.hashCode()) {
            case -1291414663:
                if (str.equals(ChannelCustomType.Types.P2P.USER)) {
                    if (!z10) {
                        if (c10 == 0) {
                            if (strEszJ2B0a2 != null) {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received_in_bank);
                            } else {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received);
                            }
                            Pair pairIvfTYNl = ivfTYNl(string, new Function1() { // from class: net.one97.paytm.chat.uth.AAnYcst
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.dUI84(strEszJ2B0a, strEszJ2B0a2, (String) obj);
                                }
                            });
                            androidx.compose.ui.text.LNd998w lNd998w = (androidx.compose.ui.text.LNd998w) pairIvfTYNl.component1();
                            ComposeList composeList = (ComposeList) pairIvfTYNl.component2();
                            mY3jR.oZ7qYn(lNd998w);
                            arrayList.addAll(composeList);
                        }
                    } else if (c10 == 0) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_sent_to_bank_ac));
                    } else if (c10 == 1) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_failed));
                    } else {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_pending));
                    }
                }
                break;
            case -803607946:
                if (str.equals(ChannelCustomType.Types.P2P.MERCHANT)) {
                    if (!z10) {
                        if (c10 == 0) {
                            if (strEszJ2B0a2 != null) {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received_in_bank);
                            } else {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received);
                            }
                            Pair pairIvfTYNl2 = ivfTYNl(string, new Function1() { // from class: net.one97.paytm.chat.uth.AAnYcst
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.dUI84(strEszJ2B0a, strEszJ2B0a2, (String) obj);
                                }
                            });
                            androidx.compose.ui.text.LNd998w lNd998w2 = (androidx.compose.ui.text.LNd998w) pairIvfTYNl2.component1();
                            ComposeList composeList2 = (ComposeList) pairIvfTYNl2.component2();
                            mY3jR.oZ7qYn(lNd998w2);
                            arrayList.addAll(composeList2);
                        }
                    } else if (c10 == 0) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_sent_to_bank_ac));
                    } else if (c10 == 1) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_failed));
                    } else {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_pending));
                    }
                }
                break;
            case 55966151:
                if (str.equals(ChannelCustomType.Types.P2C.VPAM)) {
                    if (z10) {
                        if (c10 == 0) {
                            mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_received));
                        }
                    } else if (c10 != 0) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_paid));
                    } else if (c10 != 1) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_failed));
                    } else {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_pending));
                    }
                }
                break;
            case 474319559:
                if (str.equals(ChannelCustomType.Types.P2BK.BANK)) {
                    if (!z10) {
                        if (c10 == 0) {
                            if (strEszJ2B0a2 != null) {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received_in_bank);
                            } else {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received);
                            }
                            Pair pairIvfTYNl3 = ivfTYNl(string, new Function1() { // from class: net.one97.paytm.chat.uth.AAnYcst
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.dUI84(strEszJ2B0a, strEszJ2B0a2, (String) obj);
                                }
                            });
                            androidx.compose.ui.text.LNd998w lNd998w3 = (androidx.compose.ui.text.LNd998w) pairIvfTYNl3.component1();
                            ComposeList composeList3 = (ComposeList) pairIvfTYNl3.component2();
                            mY3jR.oZ7qYn(lNd998w3);
                            arrayList.addAll(composeList3);
                        }
                    } else if (c10 == 0) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_sent_to_bank_ac));
                    } else if (c10 == 1) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_failed));
                    } else {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_pending));
                    }
                }
                break;
            case 701327165:
                if (str.equals("p2c::self_transfer")) {
                    if (c10 == 0) {
                        Pair pairIvfTYNl4 = ivfTYNl((strEszJ2B0a == null || strEszJ2B0a2 == null) ? strEszJ2B0a != null ? this.eszJ2B0a.getString(R.string.chat_pc_sent_from_to_bank) : this.eszJ2B0a.getString(R.string.chat_pc_sent_to_bank_ac) : this.eszJ2B0a.getString(R.string.chat_pc_sent_from_and_to), new Function1() { // from class: net.one97.paytm.chat.uth.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LNd998w.oZ7qYn(strEszJ2B0a, strEszJ2B0a2, (String) obj);
                            }
                        });
                        androidx.compose.ui.text.LNd998w lNd998w4 = (androidx.compose.ui.text.LNd998w) pairIvfTYNl4.component1();
                        ComposeList composeList4 = (ComposeList) pairIvfTYNl4.component2();
                        mY3jR.oZ7qYn(lNd998w4);
                        arrayList.addAll(composeList4);
                    } else if (c10 == 1) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_failed));
                    } else {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_pending));
                    }
                }
                break;
            case 1081923241:
                if (str.equals("p2c::merchant")) {
                    if (!z10) {
                        if (c10 == 0) {
                            if (strEszJ2B0a2 != null) {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received_in_bank);
                            } else {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received);
                            }
                            Pair pairIvfTYNl5 = ivfTYNl(string, new Function1() { // from class: net.one97.paytm.chat.uth.AAnYcst
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.dUI84(strEszJ2B0a, strEszJ2B0a2, (String) obj);
                                }
                            });
                            androidx.compose.ui.text.LNd998w lNd998w5 = (androidx.compose.ui.text.LNd998w) pairIvfTYNl5.component1();
                            ComposeList composeList5 = (ComposeList) pairIvfTYNl5.component2();
                            mY3jR.oZ7qYn(lNd998w5);
                            arrayList.addAll(composeList5);
                        }
                    } else if (c10 == 0) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_sent_to_bank_ac));
                    } else if (c10 == 1) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_failed));
                    } else {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_pending));
                    }
                }
                break;
            case 1732312992:
                if (str.equals(ChannelCustomType.Types.P2C.STORE)) {
                    if (z10) {
                        if (c10 == 0) {
                            mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_received));
                        }
                    } else if (c10 != 0) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_paid));
                    } else if (c10 != 1) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_failed));
                    } else {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_pending));
                    }
                }
                break;
            case 1941468006:
                if (str.equals(ChannelCustomType.Types.P2C.VPA)) {
                    if (!z10) {
                        if (c10 == 0) {
                            if (strEszJ2B0a2 != null) {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received_in_bank);
                            } else {
                                string = this.eszJ2B0a.getString(R.string.chat_pc_received);
                            }
                            Pair pairIvfTYNl6 = ivfTYNl(string, new Function1() { // from class: net.one97.paytm.chat.uth.AAnYcst
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LNd998w.dUI84(strEszJ2B0a, strEszJ2B0a2, (String) obj);
                                }
                            });
                            androidx.compose.ui.text.LNd998w lNd998w6 = (androidx.compose.ui.text.LNd998w) pairIvfTYNl6.component1();
                            ComposeList composeList6 = (ComposeList) pairIvfTYNl6.component2();
                            mY3jR.oZ7qYn(lNd998w6);
                            arrayList.addAll(composeList6);
                        }
                    } else if (c10 == 0) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_sent_to_bank_ac));
                    } else if (c10 == 1) {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_failed));
                    } else {
                        mY3jR.zPJpxWz(this.eszJ2B0a.getString(R.string.chat_pc_pending));
                    }
                }
                break;
        }
        return new Pair(mY3jR.rJCQt16(), ComposeList.INSTANCE.eszJ2B0a(arrayList));
    }

    public final kotlinx.coroutines.flow.HicDZW rjljd6i(String str, String customType, boolean z10, String source, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        return new MY3jR(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getTransactionsAsPagingData(str, customType, z10, source, vertical), this, customType);
    }

    public final HicDZW.AAnYcst zPJpxWz(final p141ei.N1vNRFSd n1vNRFSd, String str) {
        Integer numOZ7qYn;
        int i10;
        String str2;
        int i11;
        W7Cnq5 bv3FS;
        String strDUI84 = n1vNRFSd.dUI84();
        boolean z10 = StringsKt.equals(str, "p2c::self_transfer", true) || ((numOZ7qYn = n1vNRFSd.oZ7qYn()) != null && 2 == numOZ7qYn.intValue());
        long jOsx7Pl0E = n1vNRFSd.osx7Pl0E();
        Integer numZDWsfFRp = n1vNRFSd.zDWsfFRp();
        if (numZDWsfFRp != null && numZDWsfFRp.intValue() == 1) {
            i10 = 1;
        } else if (numZDWsfFRp != null && numZDWsfFRp.intValue() == 2) {
            i10 = 0;
        } else {
            if (numZDWsfFRp != null) {
                numZDWsfFRp.intValue();
            }
            i10 = 2;
        }
        Integer numZDWsfFRp2 = n1vNRFSd.zDWsfFRp();
        if (numZDWsfFRp2 != null && numZDWsfFRp2.intValue() == 1) {
            str2 = "TRANSFER_FAIL";
        } else {
            if ((numZDWsfFRp2 == null || numZDWsfFRp2.intValue() != 2) && numZDWsfFRp2 != null) {
                numZDWsfFRp2.intValue();
            }
            str2 = "TRANSFER";
        }
        Boolean boolZPJpxWz = n1vNRFSd.zPJpxWz();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolZPJpxWz, bool) || (!z10 && (i10 == 2 || i10 == 1))) {
            return new HicDZW.AAnYcst(new W7Cnq5.JmXmcSi(strDUI84, null, false, null, jOsx7Pl0E, jOsx7Pl0E, str2, false, strDUI84, null, null, null, null, "", null, false, false, 114830, null), strDUI84);
        }
        boolean z11 = z10;
        C2.RFQ3AA8 rfq3aa8 = new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), com.paytm.android.chat.data.models.messages.JQAVH.eszJ2B0a(new androidx.compose.ui.text.LNd998w.RFQ3AA8[0]));
        String strValueOf = (String) AppUtilKt.kOOHmYh("Amount parsing error", new Function0() { // from class: net.one97.paytm.chat.uth.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.qLLw0g(n1vNRFSd);
            }
        });
        if (strValueOf == null) {
            strValueOf = String.valueOf(n1vNRFSd.eszJ2B0a());
        }
        String strIvfTYNl = com.paytm.android.chat.utils.NUIvmoc.ivfTYNl(n1vNRFSd.osx7Pl0E());
        ChatMessageState chatMessageState = ChatMessageState.DELIVERED;
        String strValueOf2 = String.valueOf(n1vNRFSd.eszJ2B0a());
        if (strValueOf2.length() < 10) {
            i11 = 42;
        } else {
            i11 = strValueOf2.length() < 13 ? 32 : 30;
        }
        int i12 = i11;
        Pair pairOsx7Pl0E = osx7Pl0E(n1vNRFSd, str);
        androidx.compose.ui.text.LNd998w lNd998w = (androidx.compose.ui.text.LNd998w) pairOsx7Pl0E.component1();
        ComposeList composeList = (ComposeList) pairOsx7Pl0E.component2();
        ComposeList composeListEszJ2B0a = com.paytm.android.chat.data.models.messages.JQAVH.eszJ2B0a(new C2.MY3jR[0]);
        MessagePaymentStatus messagePaymentStatus = MessagePaymentStatus.IDLE;
        String strDUI85 = n1vNRFSd.dUI84();
        String strValueOf3 = String.valueOf(n1vNRFSd.zDWsfFRp());
        String strUTIfLNK0 = this.eszJ2B0a.uTIfLNK0(n1vNRFSd.osx7Pl0E());
        String strAXYSYCVY = n1vNRFSd.aXYSYCVY();
        String str3 = "";
        if (strAXYSYCVY == null) {
            strAXYSYCVY = "";
        }
        if (i10 != 0) {
            if (i10 != 1) {
                strAXYSYCVY = this.eszJ2B0a.getString(R.string.chat_pc_payment_pending_note);
            } else {
                p126e3.LNd998w lNd998w2 = this.eszJ2B0a;
                String strOZ7qYn = AppUtilKt.oZ7qYn(strValueOf2);
                String strQ1ORKN = lNd998w2.q1ORKN(R.string.chat_pc_payment_failed_note, strOZ7qYn == null ? strValueOf2 : strOZ7qYn);
                if (!StringsKt.isBlank(strAXYSYCVY)) {
                    str3 = " \"" + strAXYSYCVY + "\"";
                }
                strAXYSYCVY = strQ1ORKN + str3;
            }
        }
        String str4 = strAXYSYCVY;
        C2.W7Cnq5 w7Cnq5 = new C2.W7Cnq5(p171fi.MY3jR.eszJ2B0a(n1vNRFSd, "Chat"), "", n1vNRFSd.dUI84(), bool, Integer.valueOf(i10), str4, n1vNRFSd.osx7Pl0E(), CPCSyncState.SYNCED, str4);
        long jOsx7Pl0E2 = n1vNRFSd.osx7Pl0E();
        String str5 = strValueOf;
        boolean z12 = i10 == 0 && this.aXYSYCVY.uTIfLNK0("paymentCardSealOfTrustWatermark_android");
        if (i10 == 1) {
            Intrinsics.checkNotNull(strIvfTYNl);
            bv3FS = new W7Cnq5.Lx1jI(strDUI84, rfq3aa8, z11, "", jOsx7Pl0E, str5, str4, i10, strIvfTYNl, chatMessageState, null, strValueOf2, i12, false, lNd998w, composeList, false, null, composeListEszJ2B0a, false, "", messagePaymentStatus, str2, false, strDUI85, null, null, null, strValueOf3, strUTIfLNK0, "", "", w7Cnq5, null, false, true, false, false, false, false, null, jOsx7Pl0E2, null, false, null, null, null, false);
        } else {
            Intrinsics.checkNotNull(strIvfTYNl);
            bv3FS = new W7Cnq5.Bv3FS(strDUI84, rfq3aa8, z11, "", jOsx7Pl0E, str5, str4, i10, strIvfTYNl, chatMessageState, null, strValueOf2, i12, false, lNd998w, composeList, false, null, composeListEszJ2B0a, false, "", messagePaymentStatus, str2, false, strDUI85, null, null, null, strValueOf3, strUTIfLNK0, "", "", w7Cnq5, null, false, true, "", false, false, jOsx7Pl0E2, null, false, null, false, z12);
        }
        return new HicDZW.AAnYcst(bv3FS, strDUI84);
    }
}
