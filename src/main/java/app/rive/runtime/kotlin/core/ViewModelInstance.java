package app.rive.runtime.kotlin.core;

import app.rive.runtime.kotlin.core.errors.ViewModelException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001<B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0011\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0003H\u0082 J\u0011\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0003H\u0082 J\u0019\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0082 J\u0019\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0082 J\u0019\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0082 J\u0019\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0082 J\u0019\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0082 J\u0019\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0082 J\u0019\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0082 J\u0011\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0003H\u0082 J!\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0003H\u0082 J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u0010&\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u0007JX\u0010(\u001a\u0002H)\"\u000e\b\u0000\u0010)\u0018\u0001*\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u0014\u001a\u00020\u00072\u001a\b\u0004\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030+2\u0014\b\u0004\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H)0-H\u0082\b¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u0002002\u0006\u0010\u0014\u001a\u00020\u0007J\u000e\u00101\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u0007J\r\u00103\u001a\u00020\u000eH\u0001¢\u0006\u0002\b4J\u0016\u00105\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0000J\u0006\u00107\u001a\u000208J\u0016\u00109\u001a\u00020\u00002\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00070;H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00000\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lapp/rive/runtime/kotlin/core/ViewModelInstance;", "Lapp/rive/runtime/kotlin/core/NativeObject;", "unsafeCppPointer", "", "(J)V", "children", "", "", "name", "getName", "()Ljava/lang/String;", "properties", "Lapp/rive/runtime/kotlin/core/ViewModelProperty;", "cppDelete", "", "pointer", "cppDerefInstance", "cppPointer", "cppName", "cppPropertyBoolean", "path", "cppPropertyColor", "cppPropertyEnum", "cppPropertyInstance", "cppPropertyNumber", "cppPropertyString", "cppPropertyTrigger", "cppRefInstance", "cppSetInstanceProperty", "", "instancePointer", "getBooleanProperty", "Lapp/rive/runtime/kotlin/core/ViewModelBooleanProperty;", "getColorProperty", "Lapp/rive/runtime/kotlin/core/ViewModelColorProperty;", "getEnumProperty", "Lapp/rive/runtime/kotlin/core/ViewModelEnumProperty;", "getInstanceProperty", "getNumberProperty", "Lapp/rive/runtime/kotlin/core/ViewModelNumberProperty;", "getProperty", "T", "cppGetPropertyFn", "Lkotlin/Function2;", "constructor", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lapp/rive/runtime/kotlin/core/ViewModelProperty;", "getStringProperty", "Lapp/rive/runtime/kotlin/core/ViewModelStringProperty;", "getTriggerProperty", "Lapp/rive/runtime/kotlin/core/ViewModelTriggerProperty;", "pollChanges", "pollChanges$kotlin_release", "setInstanceProperty", "instance", "transfer", "Lapp/rive/runtime/kotlin/core/ViewModelInstance$Transfer;", "traverse", "parts", "", "Transfer", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ViewModelInstance extends NativeObject {
    public static final int $stable = 8;
    private Map<String, ViewModelInstance> children;
    private Map<String, ViewModelProperty<?>> properties;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\r\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lapp/rive/runtime/kotlin/core/ViewModelInstance$Transfer;", "", "instance", "Lapp/rive/runtime/kotlin/core/ViewModelInstance;", "(Lapp/rive/runtime/kotlin/core/ViewModelInstance;)V", "valid", "", "dispose", "", "end", "end$kotlin_release", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Transfer {
        public static final int $stable = 8;
        private final ViewModelInstance instance;
        private boolean valid;

        public Transfer(ViewModelInstance instance) throws ViewModelException {
            Intrinsics.checkNotNullParameter(instance, "instance");
            this.instance = instance;
            this.valid = true;
            if (instance.getRefCount() <= 0) {
                throw new ViewModelException("Cannot transfer a disposed ViewModelInstance.");
            }
            instance.cppRefInstance(instance.getCppPointer());
            instance.acquire();
        }

        public final void dispose() throws ViewModelException {
            if (this.valid) {
                this.valid = false;
                this.instance.release();
            } else {
                throw new ViewModelException("Transfer of ViewModelInstance " + this.instance + " already ended. Cannot dispose.");
            }
        }

        public final ViewModelInstance end$kotlin_release() throws ViewModelException {
            if (this.valid) {
                this.valid = false;
                return this.instance;
            }
            throw new ViewModelException("Transfer of ViewModelInstance " + this.instance + " already ended. Cannot end transfer again.");
        }
    }

    public ViewModelInstance(long j10) {
        super(j10);
        this.properties = new LinkedHashMap();
        this.children = new LinkedHashMap();
        cppRefInstance(getCppPointer());
    }

    private final native void cppDerefInstance(long cppPointer);

    private final native String cppName(long cppPointer);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long cppPropertyBoolean(long cppPointer, String path);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long cppPropertyColor(long cppPointer, String path);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long cppPropertyEnum(long cppPointer, String path);

    private final native long cppPropertyInstance(long cppPointer, String path);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long cppPropertyNumber(long cppPointer, String path);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long cppPropertyString(long cppPointer, String path);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long cppPropertyTrigger(long cppPointer, String path);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void cppRefInstance(long cppPointer);

    private final native boolean cppSetInstanceProperty(long cppPointer, String path, long instancePointer);

    private final /* synthetic */ <T extends ViewModelProperty<?>> T getProperty(String path, Function2<? super Long, ? super String, Long> cppGetPropertyFn, Function1<? super Long, ? extends T> constructor) throws ViewModelException {
        List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        List<String> listSubList = listSplit$default.subList(0, listSplit$default.size() - 1);
        String str = (String) CollectionsKt.last(listSplit$default);
        ViewModelInstance viewModelInstanceTraverse = traverse(listSubList);
        T t10 = (T) viewModelInstanceTraverse.properties.get(str);
        if (t10 != null) {
            Intrinsics.reifiedOperationMarker(3, "T");
            return t10;
        }
        long jLongValue = cppGetPropertyFn.invoke(Long.valueOf(viewModelInstanceTraverse.getCppPointer()), str).longValue();
        if (jLongValue != 0) {
            T tInvoke = constructor.invoke(Long.valueOf(jLongValue));
            viewModelInstanceTraverse.properties.put(str, tInvoke);
            getDependencies().add(tInvoke);
            return tInvoke;
        }
        throw new ViewModelException("Property not found: " + path);
    }

    private final ViewModelInstance traverse(List<String> parts) throws ViewModelException {
        if (parts.isEmpty()) {
            return this;
        }
        String str = (String) CollectionsKt.first((List) parts);
        Map<String, ViewModelInstance> map = this.children;
        ViewModelInstance viewModelInstanceTraverse$createChildInstance = map.get(str);
        if (viewModelInstanceTraverse$createChildInstance == null) {
            viewModelInstanceTraverse$createChildInstance = traverse$createChildInstance(this, str);
            map.put(str, viewModelInstanceTraverse$createChildInstance);
        }
        return viewModelInstanceTraverse$createChildInstance.traverse(parts.subList(1, parts.size()));
    }

    private static final ViewModelInstance traverse$createChildInstance(ViewModelInstance viewModelInstance, String str) throws ViewModelException {
        long jCppPropertyInstance = viewModelInstance.cppPropertyInstance(viewModelInstance.getCppPointer(), str);
        if (jCppPropertyInstance != 0) {
            ViewModelInstance viewModelInstance2 = new ViewModelInstance(jCppPropertyInstance);
            viewModelInstance.children.put(str, viewModelInstance2);
            viewModelInstance.getDependencies().add(viewModelInstance2);
            return viewModelInstance2;
        }
        throw new ViewModelException("Property not found: " + str);
    }

    @Override // app.rive.runtime.kotlin.core.NativeObject
    public void cppDelete(long pointer) {
        cppDerefInstance(pointer);
    }

    public final ViewModelBooleanProperty getBooleanProperty(String path) throws ViewModelException {
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        List<String> listSubList = listSplit$default.subList(0, listSplit$default.size() - 1);
        String str = (String) CollectionsKt.last(listSplit$default);
        ViewModelInstance viewModelInstanceTraverse = traverse(listSubList);
        ViewModelProperty<?> viewModelProperty = viewModelInstanceTraverse.properties.get(str);
        if (viewModelProperty == null) {
            long jCppPropertyBoolean = cppPropertyBoolean(viewModelInstanceTraverse.getCppPointer(), str);
            if (jCppPropertyBoolean == 0) {
                throw new ViewModelException("Property not found: " + path);
            }
            ViewModelBooleanProperty viewModelBooleanProperty = new ViewModelBooleanProperty(jCppPropertyBoolean);
            viewModelInstanceTraverse.properties.put(str, viewModelBooleanProperty);
            getDependencies().add(viewModelBooleanProperty);
            viewModelProperty = viewModelBooleanProperty;
        } else if (!(viewModelProperty instanceof ViewModelBooleanProperty)) {
            throw new ViewModelException("Property '" + str + "' exists but is not of the expected type.");
        }
        return (ViewModelBooleanProperty) viewModelProperty;
    }

    public final ViewModelColorProperty getColorProperty(String path) throws ViewModelException {
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        List<String> listSubList = listSplit$default.subList(0, listSplit$default.size() - 1);
        String str = (String) CollectionsKt.last(listSplit$default);
        ViewModelInstance viewModelInstanceTraverse = traverse(listSubList);
        ViewModelProperty<?> viewModelProperty = viewModelInstanceTraverse.properties.get(str);
        if (viewModelProperty == null) {
            long jCppPropertyColor = cppPropertyColor(viewModelInstanceTraverse.getCppPointer(), str);
            if (jCppPropertyColor == 0) {
                throw new ViewModelException("Property not found: " + path);
            }
            ViewModelColorProperty viewModelColorProperty = new ViewModelColorProperty(jCppPropertyColor);
            viewModelInstanceTraverse.properties.put(str, viewModelColorProperty);
            getDependencies().add(viewModelColorProperty);
            viewModelProperty = viewModelColorProperty;
        } else if (!(viewModelProperty instanceof ViewModelColorProperty)) {
            throw new ViewModelException("Property '" + str + "' exists but is not of the expected type.");
        }
        return (ViewModelColorProperty) viewModelProperty;
    }

    public final ViewModelEnumProperty getEnumProperty(String path) throws ViewModelException {
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        List<String> listSubList = listSplit$default.subList(0, listSplit$default.size() - 1);
        String str = (String) CollectionsKt.last(listSplit$default);
        ViewModelInstance viewModelInstanceTraverse = traverse(listSubList);
        ViewModelProperty<?> viewModelProperty = viewModelInstanceTraverse.properties.get(str);
        if (viewModelProperty == null) {
            long jCppPropertyEnum = cppPropertyEnum(viewModelInstanceTraverse.getCppPointer(), str);
            if (jCppPropertyEnum == 0) {
                throw new ViewModelException("Property not found: " + path);
            }
            ViewModelEnumProperty viewModelEnumProperty = new ViewModelEnumProperty(jCppPropertyEnum);
            viewModelInstanceTraverse.properties.put(str, viewModelEnumProperty);
            getDependencies().add(viewModelEnumProperty);
            viewModelProperty = viewModelEnumProperty;
        } else if (!(viewModelProperty instanceof ViewModelEnumProperty)) {
            throw new ViewModelException("Property '" + str + "' exists but is not of the expected type.");
        }
        return (ViewModelEnumProperty) viewModelProperty;
    }

    public final ViewModelInstance getInstanceProperty(String path) throws ViewModelException {
        Intrinsics.checkNotNullParameter(path, "path");
        return traverse(StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null));
    }

    public final String getName() {
        return cppName(getCppPointer());
    }

    public final ViewModelNumberProperty getNumberProperty(String path) throws ViewModelException {
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        List<String> listSubList = listSplit$default.subList(0, listSplit$default.size() - 1);
        String str = (String) CollectionsKt.last(listSplit$default);
        ViewModelInstance viewModelInstanceTraverse = traverse(listSubList);
        ViewModelProperty<?> viewModelProperty = viewModelInstanceTraverse.properties.get(str);
        if (viewModelProperty == null) {
            long jCppPropertyNumber = cppPropertyNumber(viewModelInstanceTraverse.getCppPointer(), str);
            if (jCppPropertyNumber == 0) {
                throw new ViewModelException("Property not found: " + path);
            }
            ViewModelNumberProperty viewModelNumberProperty = new ViewModelNumberProperty(jCppPropertyNumber);
            viewModelInstanceTraverse.properties.put(str, viewModelNumberProperty);
            getDependencies().add(viewModelNumberProperty);
            viewModelProperty = viewModelNumberProperty;
        } else if (!(viewModelProperty instanceof ViewModelNumberProperty)) {
            throw new ViewModelException("Property '" + str + "' exists but is not of the expected type.");
        }
        return (ViewModelNumberProperty) viewModelProperty;
    }

    public final ViewModelStringProperty getStringProperty(String path) throws ViewModelException {
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        List<String> listSubList = listSplit$default.subList(0, listSplit$default.size() - 1);
        String str = (String) CollectionsKt.last(listSplit$default);
        ViewModelInstance viewModelInstanceTraverse = traverse(listSubList);
        ViewModelProperty<?> viewModelProperty = viewModelInstanceTraverse.properties.get(str);
        if (viewModelProperty == null) {
            long jCppPropertyString = cppPropertyString(viewModelInstanceTraverse.getCppPointer(), str);
            if (jCppPropertyString == 0) {
                throw new ViewModelException("Property not found: " + path);
            }
            ViewModelStringProperty viewModelStringProperty = new ViewModelStringProperty(jCppPropertyString);
            viewModelInstanceTraverse.properties.put(str, viewModelStringProperty);
            getDependencies().add(viewModelStringProperty);
            viewModelProperty = viewModelStringProperty;
        } else if (!(viewModelProperty instanceof ViewModelStringProperty)) {
            throw new ViewModelException("Property '" + str + "' exists but is not of the expected type.");
        }
        return (ViewModelStringProperty) viewModelProperty;
    }

    public final void pollChanges$kotlin_release() {
        Collection<ViewModelProperty<?>> collectionValues = this.properties.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((ViewModelProperty) obj).isSubscribed$kotlin_release()) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((ViewModelProperty) it2.next()).pollChanges$kotlin_release();
        }
        Iterator<T> it3 = this.children.values().iterator();
        while (it3.hasNext()) {
            ((ViewModelInstance) it3.next()).pollChanges$kotlin_release();
        }
    }

    public final void setInstanceProperty(String path, ViewModelInstance instance) throws ViewModelException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(instance, "instance");
        List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        List<String> listSubList = listSplit$default.subList(0, listSplit$default.size() - 1);
        String str = (String) CollectionsKt.last(listSplit$default);
        ViewModelInstance viewModelInstanceTraverse = traverse(listSubList);
        if (cppSetInstanceProperty(viewModelInstanceTraverse.getCppPointer(), str, instance.getCppPointer())) {
            viewModelInstanceTraverse.children.put(str, instance);
            return;
        }
        throw new ViewModelException("Property not found: " + path + "; or instance is incompatible.");
    }

    public final Transfer transfer() {
        return new Transfer(this);
    }

    public final ViewModelTriggerProperty getTriggerProperty(String path) throws ViewModelException {
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        List<String> listSubList = listSplit$default.subList(0, listSplit$default.size() - 1);
        String str = (String) CollectionsKt.last(listSplit$default);
        ViewModelInstance viewModelInstanceTraverse = traverse(listSubList);
        ViewModelProperty<?> viewModelProperty = viewModelInstanceTraverse.properties.get(str);
        if (viewModelProperty == null) {
            long jCppPropertyTrigger = cppPropertyTrigger(viewModelInstanceTraverse.getCppPointer(), str);
            if (jCppPropertyTrigger == 0) {
                throw new ViewModelException(lqJkkIVotwJU.ucGEV + path);
            }
            ViewModelTriggerProperty viewModelTriggerProperty = new ViewModelTriggerProperty(jCppPropertyTrigger);
            viewModelInstanceTraverse.properties.put(str, viewModelTriggerProperty);
            getDependencies().add(viewModelTriggerProperty);
            viewModelProperty = viewModelTriggerProperty;
        } else if (!(viewModelProperty instanceof ViewModelTriggerProperty)) {
            throw new ViewModelException("Property '" + str + "' exists but is not of the expected type.");
        }
        return (ViewModelTriggerProperty) viewModelProperty;
    }
}
