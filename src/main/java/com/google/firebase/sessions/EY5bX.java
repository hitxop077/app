package com.google.firebase.sessions;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EY5bX {
    public static final AAnYcst osx7Pl0E = new AAnYcst(null);
    public Messenger aXYSYCVY;
    public boolean eLbhX59K;
    public final CoroutineContext eszJ2B0a;
    public final LNd998w ivfTYNl;
    public final LinkedBlockingDeque zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ServiceConnection {
        public LNd998w() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            EY5bX.this.zDWsfFRp.size();
            EY5bX.this.aXYSYCVY = new Messenger(iBinder);
            EY5bX.this.eLbhX59K = true;
            EY5bX eY5bX = EY5bX.this;
            eY5bX.yxejkub(eY5bX.zPJpxWz());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            EY5bX.this.aXYSYCVY = null;
            EY5bX.this.eLbhX59K = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Handler {
        public final CoroutineContext eszJ2B0a;

        /* JADX INFO: renamed from: com.google.firebase.sessions.EY5bX$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0889MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $sessionId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0889MY3jR(String str, Continuation<? super C0889MY3jR> continuation) {
                super(2, continuation);
                this.$sessionId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0889MY3jR(this.$sessionId, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.google.firebase.sessions.api.MY3jR mY3jR = com.google.firebase.sessions.api.MY3jR.eszJ2B0a;
                    this.label = 1;
                    obj = mY3jR.eLbhX59K(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Collection<com.google.firebase.sessions.api.AAnYcst> collectionValues = ((Map) obj).values();
                String str = this.$sessionId;
                for (com.google.firebase.sessions.api.AAnYcst aAnYcst : collectionValues) {
                    aAnYcst.eLbhX59K(new com.google.firebase.sessions.api.AAnYcst.C0894AAnYcst(str));
                    Objects.toString(aAnYcst.aXYSYCVY());
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0889MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CoroutineContext backgroundDispatcher) {
            super(Looper.getMainLooper());
            Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
            this.eszJ2B0a = backgroundDispatcher;
        }

        public final void eszJ2B0a(String str) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(this.eszJ2B0a), null, null, new C0889MY3jR(str, null), 3, null);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String string;
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what != 3) {
                msg.toString();
                super.handleMessage(msg);
                return;
            }
            Bundle data = msg.getData();
            if (data == null || (string = data.getString("SessionUpdateExtra")) == null) {
                string = "";
            }
            eszJ2B0a(string);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Message> $messages;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.compareValues(Long.valueOf(((Message) obj).getWhen()), Long.valueOf(((Message) obj2).getWhen()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(List<Message> list, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$messages = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EY5bX.this.new RFQ3AA8(this.$messages, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.google.firebase.sessions.api.MY3jR mY3jR = com.google.firebase.sessions.api.MY3jR.eszJ2B0a;
                this.label = 1;
                obj = mY3jR.eLbhX59K(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Map map = (Map) obj;
            if (!map.isEmpty()) {
                Collection collectionValues = map.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it2 = collectionValues.iterator();
                    while (it2.hasNext()) {
                        if (((com.google.firebase.sessions.api.AAnYcst) it2.next()).eszJ2B0a()) {
                            List listSortedWith = CollectionsKt.sortedWith(CollectionsKt.filterNotNull(CollectionsKt.mutableListOf(EY5bX.this.q1ORKN(this.$messages, 2), EY5bX.this.q1ORKN(this.$messages, 1))), new MY3jR());
                            EY5bX eY5bX = EY5bX.this;
                            Iterator it3 = listSortedWith.iterator();
                            while (it3.hasNext()) {
                                eY5bX.mTWLV((Message) it3.next());
                            }
                            break;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public EY5bX(CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.eszJ2B0a = backgroundDispatcher;
        this.zDWsfFRp = new LinkedBlockingDeque(20);
        this.ivfTYNl = new LNd998w();
    }

    public final void mTWLV(Message message) {
        if (this.aXYSYCVY == null) {
            uTIfLNK0(message);
            return;
        }
        try {
            int i10 = message.what;
            Messenger messenger = this.aXYSYCVY;
            if (messenger != null) {
                messenger.send(message);
            }
        } catch (RemoteException unused) {
            int i11 = message.what;
            uTIfLNK0(message);
        }
    }

    public final void oZ7qYn() {
        uYRSwDm(2);
    }

    public final Message q1ORKN(List list, int i10) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((Message) obj2).what == i10) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                long when = ((Message) next).getWhen();
                do {
                    Object next2 = it2.next();
                    long when2 = ((Message) next2).getWhen();
                    if (when < when2) {
                        next = next2;
                        when = when2;
                    }
                } while (it2.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Message) obj;
    }

    public final void qLLw0g() {
        uYRSwDm(1);
    }

    public final void rjljd6i(AfGFIA sessionLifecycleServiceBinder) {
        Intrinsics.checkNotNullParameter(sessionLifecycleServiceBinder, "sessionLifecycleServiceBinder");
        sessionLifecycleServiceBinder.eszJ2B0a(new Messenger(new MY3jR(this.eszJ2B0a)), this.ivfTYNl);
    }

    public final void uTIfLNK0(Message message) {
        if (!this.zDWsfFRp.offer(message)) {
            int i10 = message.what;
        } else {
            int i11 = message.what;
            this.zDWsfFRp.size();
        }
    }

    public final void uYRSwDm(int i10) {
        List listZPJpxWz = zPJpxWz();
        Message messageObtain = Message.obtain(null, i10, 0, 0);
        Intrinsics.checkNotNullExpressionValue(messageObtain, "obtain(null, messageCode, 0, 0)");
        listZPJpxWz.add(messageObtain);
        yxejkub(listZPJpxWz);
    }

    public final IDClkQ0 yxejkub(List list) {
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(this.eszJ2B0a), null, null, new RFQ3AA8(list, null), 3, null);
    }

    public final List zPJpxWz() {
        ArrayList arrayList = new ArrayList();
        this.zDWsfFRp.drainTo(arrayList);
        return arrayList;
    }
}
