package p104db;

import Ac.RFQ3AA8;
import Z9.Ncz6mJ;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Params;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LksRT6 extends SuspendLambda implements Function2 {
    public int ihueSqAL;
    public final /* synthetic */ Context yDLVZ;
    public final /* synthetic */ Rule zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(Rule rule, Context context, Continuation continuation) {
        super(2, continuation);
        this.zhrt = rule;
        this.yDLVZ = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LksRT6(this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new LksRT6(this.zhrt, this.yDLVZ, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0167 A[PHI: r0
  0x0167: PHI (r0v10 java.util.ArrayList) = (r0v2 java.util.ArrayList), (r0v27 java.util.ArrayList) binds: [B:71:0x0165, B:67:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [klo.yui.bnm.NativeInteractor] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        ?? EmptyList;
        ?? EmptyList2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.ihueSqAL;
        int i11 = 0;
        try {
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<Params> addparmsList = this.zhrt.getAddparmsList();
                    if (addparmsList != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = addparmsList.iterator();
                        while (it2.hasNext()) {
                            String addpar2 = ((Params) it2.next()).getAddpar2();
                            if (addpar2 != null) {
                                arrayList2.add(addpar2);
                            }
                        }
                        EmptyList = new ArrayList();
                        int size = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size) {
                            Object obj2 = arrayList2.get(i12);
                            i12++;
                            String str = (String) obj2;
                            if (!StringsKt.isBlank(str) && !Intrinsics.areEqual(str, RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                                EmptyList.add(obj2);
                            }
                        }
                    } else {
                        EmptyList = CollectionsKt.emptyList();
                    }
                    LogUtil logUtil = LogUtil.INSTANCE;
                    ArrayList arrayList3 = GMtmhHQ.eszJ2B0a;
                    Objects.toString(EmptyList);
                    logUtil.getClass();
                    if (!EmptyList.isEmpty()) {
                        String rmpmpa = NativeInteractor.INSTANCE.getRMPMPA(EmptyList);
                        if (!Intrinsics.areEqual(rmpmpa, "G")) {
                            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.xAepMXB(this.zhrt, rmpmpa);
                        }
                        Unit unit = Unit.INSTANCE;
                        ArrayList arrayList4 = GMtmhHQ.eszJ2B0a;
                        Objects.toString(arrayList4);
                        if (arrayList4.isEmpty()) {
                            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
                            Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                            return unit;
                        }
                        Ncz6mJ ncz6mJ3 = Ncz6mJ.eszJ2B0a;
                        Ncz6mJ.xAepMXB(this.zhrt, arrayList4.toString());
                        return unit;
                    }
                    O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
                    Context context = this.yDLVZ;
                    this.ihueSqAL = 1;
                    obj = o4Wup9pT.aXYSYCVY(context, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List<PackageInfo> list = (List) obj;
                List<Params> addparmsList2 = this.zhrt.getAddparmsList();
                if (addparmsList2 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it3 = addparmsList2.iterator();
                    while (it3.hasNext()) {
                        String addpar1 = ((Params) it3.next()).getAddpar1();
                        if (addpar1 != null) {
                            arrayList5.add(addpar1);
                        }
                    }
                    EmptyList2 = new ArrayList();
                    int size2 = arrayList5.size();
                    while (i11 < size2) {
                        Object obj3 = arrayList5.get(i11);
                        i11++;
                        String str2 = (String) obj3;
                        if (!StringsKt.isBlank(str2) && !Intrinsics.areEqual(str2, RFQ3AA8.GTM_CONSTANTS_SEPERATER)) {
                            EmptyList2.add(obj3);
                        }
                    }
                } else {
                    EmptyList2 = CollectionsKt.emptyList();
                }
                LogUtil logUtil2 = LogUtil.INSTANCE;
                ArrayList arrayList6 = GMtmhHQ.eszJ2B0a;
                Objects.toString(EmptyList2);
                logUtil2.getClass();
                for (PackageInfo packageInfo : list) {
                    ArrayList arrayList7 = GMtmhHQ.eszJ2B0a;
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    Intrinsics.checkNotNull(applicationInfo);
                    GMtmhHQ.eLbhX59K(applicationInfo, EmptyList2);
                }
                LogUtil logUtil3 = LogUtil.INSTANCE;
                arrayList = GMtmhHQ.eszJ2B0a;
                Objects.toString(arrayList);
                logUtil3.getClass();
                if (arrayList.isEmpty()) {
                    Ncz6mJ ncz6mJ4 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
                } else {
                    Ncz6mJ ncz6mJ5 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.zhrt, arrayList.toString());
                }
            } catch (Exception e10) {
                LogUtil logUtil4 = LogUtil.INSTANCE;
                ArrayList arrayList8 = GMtmhHQ.eszJ2B0a;
                e10.toString();
                logUtil4.getClass();
                arrayList = GMtmhHQ.eszJ2B0a;
                Objects.toString(arrayList);
                if (!arrayList.isEmpty()) {
                    Ncz6mJ ncz6mJ6 = Ncz6mJ.eszJ2B0a;
                    Ncz6mJ.xAepMXB(this.zhrt, arrayList.toString());
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            LogUtil logUtil5 = LogUtil.INSTANCE;
            ArrayList arrayList9 = GMtmhHQ.eszJ2B0a;
            Objects.toString(arrayList9);
            logUtil5.getClass();
            if (arrayList9.isEmpty()) {
                Ncz6mJ ncz6mJ7 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.zhrt.getRuleid(), this.zhrt);
            } else {
                Ncz6mJ ncz6mJ8 = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.xAepMXB(this.zhrt, arrayList9.toString());
            }
            throw th2;
        }
    }
}
