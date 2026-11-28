package androidx.room;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class RNKsLmd {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<B7egvu, Continuation<Object>, Object> $block;
        final /* synthetic */ Qq2TyU2J $this_useReaderConnection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Qq2TyU2J qq2TyU2J, Function2<? super B7egvu, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_useReaderConnection = qq2TyU2J;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$this_useReaderConnection, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Qq2TyU2J qq2TyU2J = this.$this_useReaderConnection;
            Function2<B7egvu, Continuation<Object>, Object> function2 = this.$block;
            this.label = 1;
            Object objUseConnection$room_runtime_release = qq2TyU2J.useConnection$room_runtime_release(true, function2, this);
            return objUseConnection$room_runtime_release == coroutine_suspended ? coroutine_suspended : objUseConnection$room_runtime_release;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void aXYSYCVY(Qq2TyU2J qq2TyU2J, XbU7b configuration) {
        Intrinsics.checkNotNullParameter(qq2TyU2J, "<this>");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<KClass<? extends lf2n1xp.MY3jR>> requiredAutoMigrationSpecClasses = qq2TyU2J.getRequiredAutoMigrationSpecClasses();
        int size = configuration.jAM6dcNA.size();
        boolean[] zArr = new boolean[size];
        Iterator<KClass<? extends lf2n1xp.MY3jR>> it2 = requiredAutoMigrationSpecClasses.iterator();
        while (true) {
            int i10 = -1;
            if (!it2.hasNext()) {
                int size2 = configuration.jAM6dcNA.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i11 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i11 < 0) {
                            break;
                        } else {
                            size2 = i11;
                        }
                    }
                }
                for (lf2n1xp.AAnYcst aAnYcst : qq2TyU2J.createAutoMigrations(linkedHashMap)) {
                    if (!configuration.zDWsfFRp.eLbhX59K(aAnYcst.startVersion, aAnYcst.endVersion)) {
                        configuration.zDWsfFRp.eszJ2B0a(aAnYcst);
                    }
                }
                return;
            }
            KClass<? extends lf2n1xp.MY3jR> next = it2.next();
            int size3 = configuration.jAM6dcNA.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i12 = size3 - 1;
                    if (next.isInstance(configuration.jAM6dcNA.get(size3))) {
                        zArr[size3] = true;
                        i10 = size3;
                        break;
                    } else if (i12 < 0) {
                        break;
                    } else {
                        size3 = i12;
                    }
                }
            }
            if (i10 < 0) {
                throw new IllegalArgumentException(("A required auto migration spec (" + next.getQualifiedName() + ") is missing in the database configuration.").toString());
            }
            linkedHashMap.put(next, configuration.jAM6dcNA.get(i10));
        }
    }

    public static final void eLbhX59K(Set migrationStartAndEndVersions, Set migrationsNotRequiredFrom) {
        Intrinsics.checkNotNullParameter(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        Intrinsics.checkNotNullParameter(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (migrationStartAndEndVersions.isEmpty()) {
            return;
        }
        Iterator it2 = migrationStartAndEndVersions.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: " + iIntValue).toString());
            }
        }
    }

    public static final Object eszJ2B0a(Qq2TyU2J qq2TyU2J, Function2 function2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(qq2TyU2J.getCoroutineScope().getCoroutineContext(), new MY3jR(qq2TyU2J, function2, null), continuation);
    }

    public static final void zDWsfFRp(Qq2TyU2J qq2TyU2J, XbU7b configuration) {
        Intrinsics.checkNotNullParameter(qq2TyU2J, "<this>");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Map<KClass<?>, List<KClass<?>>> requiredTypeConverterClassesMap$room_runtime_release = qq2TyU2J.getRequiredTypeConverterClassesMap$room_runtime_release();
        boolean[] zArr = new boolean[configuration.rJCQt16.size()];
        for (Map.Entry<KClass<?>, List<KClass<?>>> entry : requiredTypeConverterClassesMap$room_runtime_release.entrySet()) {
            KClass<?> key = entry.getKey();
            for (KClass<?> kClass : entry.getValue()) {
                int size = configuration.rJCQt16.size() - 1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                while (true) {
                    int i10 = size - 1;
                    if (kClass.isInstance(configuration.rJCQt16.get(size))) {
                        zArr[size] = true;
                        break;
                    } else {
                        if (i10 < 0) {
                            size = -1;
                            break;
                        }
                        size = i10;
                    }
                }
                if (size < 0) {
                    throw new IllegalArgumentException(("A required type converter (" + kClass.getQualifiedName() + ") for " + key.getQualifiedName() + " is missing in the database configuration.").toString());
                }
                qq2TyU2J.addTypeConverter$room_runtime_release(kClass, configuration.rJCQt16.get(size));
            }
        }
        int size2 = configuration.rJCQt16.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            if (!zArr[size2]) {
                throw new IllegalArgumentException("Unexpected type converter " + configuration.rJCQt16.get(size2) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i11 < 0) {
                return;
            } else {
                size2 = i11;
            }
        }
    }
}
