package net.one97.paytm.phoenix.service;

import android.content.Context;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Result;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RkdvoZ;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements TextToSpeech.OnInitListener {
    public static TextToSpeech aXYSYCVY;
    public static Set ivfTYNl;
    public static boolean zDWsfFRp;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static H8UuVVi eLbhX59K = RkdvoZ.aXYSYCVY(null, 1, null);
    public static final int osx7Pl0E = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $locale;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$locale = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$locale, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.eLbhX59K()) {
                return CollectionsKt.emptyList();
            }
            Set set = MY3jR.ivfTYNl;
            if (set != null) {
                String str = this.$locale;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set) {
                    if (StringsKt.equals(((Voice) obj2).getLocale().getCountry(), str, true)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Voice) it2.next()).getLocale().toLanguageTag());
                }
                List listDistinct = CollectionsKt.distinct(arrayList2);
                if (listDistinct != null) {
                    return listDistinct;
                }
            }
            return CollectionsKt.emptyList();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<String>> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TextToSpeech textToSpeech = MY3jR.aXYSYCVY;
            Integer numBoxInt = textToSpeech != null ? Boxing.boxInt(textToSpeech.stop()) : null;
            if (numBoxInt == null || numBoxInt.intValue() != 0) {
                throw new IllegalStateException("Failed to stop TTS.");
            }
            Result.Companion companion = Result.INSTANCE;
            return Result.m428boximpl(Result.m429constructorimpl(Unit.INSTANCE));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Result<Unit>> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $language;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$language = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$language, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.eLbhX59K()) {
                return CollectionsKt.emptyList();
            }
            Set set = MY3jR.ivfTYNl;
            if (set == null) {
                return CollectionsKt.emptyList();
            }
            String str = this.$language;
            ArrayList<Voice> arrayList = new ArrayList();
            for (Object obj2 : set) {
                if (StringsKt.equals(((Voice) obj2).getLocale().toLanguageTag(), str, true)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (Voice voice : arrayList) {
                arrayList2.add(MapsKt.mapOf(TuplesKt.to("name", voice.getName()), TuplesKt.to("isNetworkConnectionRequired", Boxing.boxBoolean(voice.isNetworkConnectionRequired()))));
            }
            return arrayList2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<? extends Map<String, ? extends Object>>> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.service.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1839MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1839MY3jR(Continuation<? super C1839MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objZDWsfFRp = MY3jR.this.zDWsfFRp(null, this);
            return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Result.m428boximpl(objZDWsfFRp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objDUI84 = MY3jR.this.dUI84(null, null, this);
            return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Result.m428boximpl(objDUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objIvfTYNl = MY3jR.this.ivfTYNl(null, this);
            return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Result.m428boximpl(objIvfTYNl);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objOZ7qYn = MY3jR.this.oZ7qYn(this);
            return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Result.m428boximpl(objOZ7qYn);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ String $text;
        final /* synthetic */ String $voiceName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, String str2, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$voiceName = str;
            this.$text = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$voiceName, this.$text, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Voice voice;
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Set set = MY3jR.ivfTYNl;
            if (set != null) {
                String str = this.$voiceName;
                Iterator it2 = set.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((Voice) next).getName(), str));
                voice = (Voice) next;
            } else {
                voice = null;
            }
            if (voice == null) {
                throw new IllegalArgumentException("Voice '" + this.$voiceName + "' not found.");
            }
            TextToSpeech textToSpeech = MY3jR.aXYSYCVY;
            if (textToSpeech != null) {
                textToSpeech.setVoice(voice);
            }
            TextToSpeech textToSpeech2 = MY3jR.aXYSYCVY;
            if (textToSpeech2 != null) {
                return Boxing.boxInt(textToSpeech2.speak(this.$text, 0, null, UUID.randomUUID().toString()));
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Integer> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r8, r2, r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object dUI84(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof net.one97.paytm.phoenix.service.MY3jR.N1vNRFSd
            if (r0 == 0) goto L13
            r0 = r8
            net.one97.paytm.phoenix.service.MY3jR$N1vNRFSd r0 = (net.one97.paytm.phoenix.service.MY3jR.N1vNRFSd) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.phoenix.service.MY3jR$N1vNRFSd r0 = new net.one97.paytm.phoenix.service.MY3jR$N1vNRFSd
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2c
            goto L72
        L2c:
            r6 = move-exception
            goto L83
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2c
            goto L53
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6     // Catch: java.lang.Exception -> L2c
            r0.L$1 = r7     // Catch: java.lang.Exception -> L2c
            r0.label = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r8 = r5.eLbhX59K(r0)     // Catch: java.lang.Exception -> L2c
            if (r8 != r1) goto L53
            goto L71
        L53:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> L2c
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Exception -> L2c
            if (r8 == 0) goto L7b
            kotlinx.coroutines.MNBnd r8 = kotlinx.coroutines.Q5YIo.eLbhX59K()     // Catch: java.lang.Exception -> L2c
            net.one97.paytm.phoenix.service.MY3jR$XbU7b r2 = new net.one97.paytm.phoenix.service.MY3jR$XbU7b     // Catch: java.lang.Exception -> L2c
            r4 = 0
            r2.<init>(r7, r6, r4)     // Catch: java.lang.Exception -> L2c
            r0.L$0 = r4     // Catch: java.lang.Exception -> L2c
            r0.L$1 = r4     // Catch: java.lang.Exception -> L2c
            r0.label = r3     // Catch: java.lang.Exception -> L2c
            java.lang.Object r6 = kotlinx.coroutines.HicDZW.dUI84(r8, r2, r0)     // Catch: java.lang.Exception -> L2c
            if (r6 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Exception -> L2c
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L2c
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r6)     // Catch: java.lang.Exception -> L2c
            return r6
        L7b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L2c
            java.lang.String r7 = "TTS is not initialized."
            r6.<init>(r7)     // Catch: java.lang.Exception -> L2c
            throw r6     // Catch: java.lang.Exception -> L2c
        L83:
            net.one97.paytm.phoenix.util.YcaGN r7 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r8 = r6.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error speaking: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.lang.String r0 = "PhoenixTtsService"
            r7.aXYSYCVY(r0, r8)
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.service.MY3jR.dUI84(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object eLbhX59K(Continuation continuation) {
        return eLbhX59K.rjljd6i(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        if (r7 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ivfTYNl(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof net.one97.paytm.phoenix.service.MY3jR.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r7
            net.one97.paytm.phoenix.service.MY3jR$RFQ3AA8 r0 = (net.one97.paytm.phoenix.service.MY3jR.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.phoenix.service.MY3jR$RFQ3AA8 r0 = new net.one97.paytm.phoenix.service.MY3jR$RFQ3AA8
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2c
            goto L69
        L2c:
            r6 = move-exception
            goto L78
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2c
            goto L4c
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6     // Catch: java.lang.Exception -> L2c
            r0.label = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r7 = r5.eLbhX59K(r0)     // Catch: java.lang.Exception -> L2c
            if (r7 != r1) goto L4c
            goto L68
        L4c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Exception -> L2c
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Exception -> L2c
            if (r7 == 0) goto L70
            kotlinx.coroutines.UjGBKKw r7 = kotlinx.coroutines.Q5YIo.aXYSYCVY()     // Catch: java.lang.Exception -> L2c
            net.one97.paytm.phoenix.service.MY3jR$LNd998w r2 = new net.one97.paytm.phoenix.service.MY3jR$LNd998w     // Catch: java.lang.Exception -> L2c
            r4 = 0
            r2.<init>(r6, r4)     // Catch: java.lang.Exception -> L2c
            r0.L$0 = r4     // Catch: java.lang.Exception -> L2c
            r0.label = r3     // Catch: java.lang.Exception -> L2c
            java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r7, r2, r0)     // Catch: java.lang.Exception -> L2c
            if (r7 != r1) goto L69
        L68:
            return r1
        L69:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Exception -> L2c
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r7)     // Catch: java.lang.Exception -> L2c
            return r6
        L70:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L2c
            java.lang.String r7 = "TTS is not initialized."
            r6.<init>(r7)     // Catch: java.lang.Exception -> L2c
            throw r6     // Catch: java.lang.Exception -> L2c
        L78:
            net.one97.paytm.phoenix.util.YcaGN r7 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r0 = r6.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error getting voices: "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "PhoenixTtsService"
            r7.aXYSYCVY(r1, r0)
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.service.MY3jR.ivfTYNl(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        if (r6 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object oZ7qYn(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof net.one97.paytm.phoenix.service.MY3jR.W7Cnq5
            if (r0 == 0) goto L13
            r0 = r6
            net.one97.paytm.phoenix.service.MY3jR$W7Cnq5 r0 = (net.one97.paytm.phoenix.service.MY3jR.W7Cnq5) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.phoenix.service.MY3jR$W7Cnq5 r0 = new net.one97.paytm.phoenix.service.MY3jR$W7Cnq5
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L2c
            goto L61
        L2c:
            r6 = move-exception
            goto L70
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L2c
            goto L46
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r6 = r5.eLbhX59K(r0)     // Catch: java.lang.Exception -> L2c
            if (r6 != r1) goto L46
            goto L60
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Exception -> L2c
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Exception -> L2c
            if (r6 == 0) goto L68
            kotlinx.coroutines.MNBnd r6 = kotlinx.coroutines.Q5YIo.eLbhX59K()     // Catch: java.lang.Exception -> L2c
            net.one97.paytm.phoenix.service.MY3jR$GU39Hcg r2 = new net.one97.paytm.phoenix.service.MY3jR$GU39Hcg     // Catch: java.lang.Exception -> L2c
            r4 = 0
            r2.<init>(r4)     // Catch: java.lang.Exception -> L2c
            r0.label = r3     // Catch: java.lang.Exception -> L2c
            java.lang.Object r6 = kotlinx.coroutines.HicDZW.dUI84(r6, r2, r0)     // Catch: java.lang.Exception -> L2c
            if (r6 != r1) goto L61
        L60:
            return r1
        L61:
            kotlin.Result r6 = (kotlin.Result) r6     // Catch: java.lang.Exception -> L2c
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Exception -> L2c
            return r6
        L68:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L2c
            java.lang.String r0 = "TTS is not initialized."
            r6.<init>(r0)     // Catch: java.lang.Exception -> L2c
            throw r6     // Catch: java.lang.Exception -> L2c
        L70:
            net.one97.paytm.phoenix.util.YcaGN r0 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r1 = r6.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error stopping TTS: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "PhoenixTtsService"
            r0.aXYSYCVY(r2, r1)
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.service.MY3jR.oZ7qYn(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int i10) {
        if (i10 != 0) {
            zDWsfFRp = false;
            eLbhX59K.uYRSwDm(Boolean.FALSE);
            YcaGN.eszJ2B0a.aXYSYCVY("PhoenixTtsService", "TTS Initialization failed");
        } else {
            TextToSpeech textToSpeech = aXYSYCVY;
            ivfTYNl = textToSpeech != null ? textToSpeech.getVoices() : null;
            zDWsfFRp = true;
            eLbhX59K.uYRSwDm(Boolean.TRUE);
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixTtsService", "TTS Initialized successfully");
        }
    }

    public final synchronized void osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!zDWsfFRp && !eLbhX59K.yxejkub()) {
            eLbhX59K = RkdvoZ.aXYSYCVY(null, 1, null);
            aXYSYCVY = new TextToSpeech(context.getApplicationContext(), this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        if (r7 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zDWsfFRp(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof net.one97.paytm.phoenix.service.MY3jR.C1839MY3jR
            if (r0 == 0) goto L13
            r0 = r7
            net.one97.paytm.phoenix.service.MY3jR$MY3jR r0 = (net.one97.paytm.phoenix.service.MY3jR.C1839MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.phoenix.service.MY3jR$MY3jR r0 = new net.one97.paytm.phoenix.service.MY3jR$MY3jR
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2c
            goto L69
        L2c:
            r6 = move-exception
            goto L78
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2c
            goto L4c
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L2c
            r0.label = r4     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r7 = r5.eLbhX59K(r0)     // Catch: java.lang.Throwable -> L2c
            if (r7 != r1) goto L4c
            goto L68
        L4c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L2c
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L2c
            if (r7 == 0) goto L70
            kotlinx.coroutines.UjGBKKw r7 = kotlinx.coroutines.Q5YIo.aXYSYCVY()     // Catch: java.lang.Throwable -> L2c
            net.one97.paytm.phoenix.service.MY3jR$AAnYcst r2 = new net.one97.paytm.phoenix.service.MY3jR$AAnYcst     // Catch: java.lang.Throwable -> L2c
            r4 = 0
            r2.<init>(r6, r4)     // Catch: java.lang.Throwable -> L2c
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L2c
            r0.label = r3     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r7, r2, r0)     // Catch: java.lang.Throwable -> L2c
            if (r7 != r1) goto L69
        L68:
            return r1
        L69:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r7)     // Catch: java.lang.Throwable -> L2c
            return r6
        L70:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2c
            java.lang.String r7 = "TTS is not initialized."
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L2c
            throw r6     // Catch: java.lang.Throwable -> L2c
        L78:
            net.one97.paytm.phoenix.util.YcaGN r7 = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a
            java.lang.String r0 = r6.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error getting supported languages: "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "PhoenixTtsService"
            r7.aXYSYCVY(r1, r0)
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m429constructorimpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.service.MY3jR.zDWsfFRp(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
