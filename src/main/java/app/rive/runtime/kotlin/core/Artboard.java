package app.rive.runtime.kotlin.core;

import android.graphics.RectF;
import app.rive.runtime.kotlin.core.errors.AnimationException;
import app.rive.runtime.kotlin.core.errors.StateMachineException;
import app.rive.runtime.kotlin.core.errors.StateMachineInputException;
import app.rive.runtime.kotlin.core.errors.TextValueRunException;
import app.rive.runtime.kotlin.core.errors.ViewModelException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Typography;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u001dH\u0016J\u0010\u00109\u001a\u00020\u00152\u0006\u0010:\u001a\u00020\bH\u0016J\u0010\u00109\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\rH\u0016J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<H\u0012J\u0019\u0010>\u001a\u0002072\u0006\u0010?\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u001dH\u0092 J\u0019\u0010@\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\bH\u0092 J\u0019\u0010A\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\rH\u0092 J\u0011\u0010B\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0003H\u0092 J\u0019\u0010C\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\bH\u0092 J\u0011\u0010D\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0003H\u0092 J\u0011\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u0003H\u0096 J\u0019\u0010H\u001a\u00020F2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u0003H\u0092 J1\u0010J\u001a\u00020F2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010I\u001a\u00020\u00032\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u001dH\u0092 J\u0019\u0010P\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\rH\u0092 J!\u0010Q\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH\u0092 J\u001b\u0010S\u001a\u0004\u0018\u00010\r2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\rH\u0092 J#\u0010T\u001a\u0004\u0018\u00010\r2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH\u0092 J\u0011\u0010U\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u0003H\u0092 J\u0011\u0010V\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u0003H\u0092 J\u0011\u0010W\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u0003H\u0092 J!\u0010X\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH\u0092 J\u0011\u0010Y\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u0003H\u0092 J\u0011\u0010Z\u001a\u00020F2\u0006\u0010?\u001a\u00020\u0003H\u0092 J\u0019\u0010[\u001a\u00020F2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001dH\u0092 J\u0019\u0010\\\u001a\u00020F2\u0006\u0010?\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u001dH\u0092 J!\u0010]\u001a\u0002072\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\r2\u0006\u0010^\u001a\u00020\rH\u0092 J)\u0010_\u001a\u0002072\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\r2\u0006\u0010^\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH\u0092 J\u0019\u0010`\u001a\u00020F2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\u0003H\u0092 J\u0019\u0010b\u001a\u00020F2\u0006\u0010?\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u001dH\u0092 J\u0019\u0010c\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\bH\u0092 J\u0019\u0010d\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\rH\u0092 J\u0011\u0010e\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u0003H\u0092 J\u0019\u0010f\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\bH\u0092 J\u0010\u0010g\u001a\u00020F2\u0006\u0010h\u001a\u00020\u0003H\u0017J*\u0010g\u001a\u00020F2\u0006\u0010h\u001a\u00020\u00032\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\b\b\u0002\u0010O\u001a\u00020\u001dH\u0017J\u0012\u0010i\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\rH\u0016J\u001a\u0010i\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH\u0016J\u0018\u0010=\u001a\u00020<2\u0006\u0010#\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH\u0016J\u0010\u0010j\u001a\u00020*2\u0006\u0010k\u001a\u00020lH\u0016J\b\u0010m\u001a\u00020FH\u0016J\u0018\u0010n\u001a\u00020F2\u0006\u0010#\u001a\u00020\r2\u0006\u0010o\u001a\u00020\rH\u0016J \u0010n\u001a\u00020F2\u0006\u0010#\u001a\u00020\r2\u0006\u0010o\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH\u0016J\u0010\u0010p\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\bH\u0016J\u0010\u0010p\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\rH\u0016J\u0010\u0010q\u001a\u00020r2\u0006\u0010#\u001a\u00020\rH\u0016J\u0018\u0010q\u001a\u00020r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010R\u001a\u00020\rH\u0016R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\nR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u000fR(\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u001c\u001a\u0004\u0018\u00010*@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u0010 \"\u0004\b2\u0010\"R$\u00103\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u0010 \"\u0004\b5\u0010\"¨\u0006s"}, d2 = {"Lapp/rive/runtime/kotlin/core/Artboard;", "Lapp/rive/runtime/kotlin/core/NativeObject;", "unsafeCppPointer", "", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "(JLjava/util/concurrent/locks/ReentrantLock;)V", "animationCount", "", "getAnimationCount", "()I", "animationNames", "", "", "getAnimationNames", "()Ljava/util/List;", "bounds", "Landroid/graphics/RectF;", "getBounds", "()Landroid/graphics/RectF;", "firstAnimation", "Lapp/rive/runtime/kotlin/core/LinearAnimationInstance;", "getFirstAnimation", "()Lapp/rive/runtime/kotlin/core/LinearAnimationInstance;", "firstStateMachine", "Lapp/rive/runtime/kotlin/core/StateMachineInstance;", "getFirstStateMachine", "()Lapp/rive/runtime/kotlin/core/StateMachineInstance;", "value", "", "height", "getHeight", "()F", "setHeight", "(F)V", "name", "getName", "()Ljava/lang/String;", "stateMachineCount", "getStateMachineCount", "stateMachineNames", "getStateMachineNames", "Lapp/rive/runtime/kotlin/core/ViewModelInstance;", "viewModelInstance", "getViewModelInstance", "()Lapp/rive/runtime/kotlin/core/ViewModelInstance;", "setViewModelInstance", "(Lapp/rive/runtime/kotlin/core/ViewModelInstance;)V", "volume", "getVolume", "setVolume$kotlin_release", SFMiYa.WIDTH, "getWidth", "setWidth", "advance", "", "elapsedTime", "animation", "index", "convertInput", "Lapp/rive/runtime/kotlin/core/SMIInput;", "input", "cppAdvance", "cppPointer", "cppAnimationByIndex", "cppAnimationByName", "cppAnimationCount", "cppAnimationNameByIndex", "cppBounds", "cppDelete", "", "pointer", "cppDraw", "rendererPointer", "cppDrawAligned", "fit", "Lapp/rive/runtime/kotlin/core/Fit;", "alignment", "Lapp/rive/runtime/kotlin/core/Alignment;", "scaleFactor", "cppFindTextValueRun", "cppFindTextValueRunAtPath", "path", "cppFindValueOfTextValueRun", "cppFindValueOfTextValueRunAtPath", "cppGetArtboardHeight", "cppGetArtboardWidth", "cppGetVolume", "cppInputByNameAtPath", "cppName", "cppResetArtboardSize", "cppSetArtboardHeight", "cppSetArtboardWidth", "cppSetValueOfTextValueRun", "newText", "cppSetValueOfTextValueRunAtPath", "cppSetViewModelInstance", "instancePointer", "cppSetVolume", "cppStateMachineByIndex", "cppStateMachineByName", "cppStateMachineCount", "cppStateMachineNameByIndex", "draw", "rendererAddress", "getTextRunValue", "receiveViewModelInstance", "transfer", "Lapp/rive/runtime/kotlin/core/ViewModelInstance$Transfer;", "resetArtboardSize", "setTextRunValue", "textValue", "stateMachine", "textRun", "Lapp/rive/runtime/kotlin/core/RiveTextValueRun;", "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class Artboard extends NativeObject {
    public static final int $stable = 8;
    private final ReentrantLock lock;
    private ViewModelInstance viewModelInstance;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Artboard(long j10, ReentrantLock lock) {
        super(j10);
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.lock = lock;
    }

    private SMIInput convertInput(SMIInput input) throws StateMachineInputException {
        if (input.isBoolean()) {
            return new SMIBoolean(input.getCppPointer());
        }
        if (input.isTrigger()) {
            return new SMITrigger(input.getCppPointer());
        }
        if (input.isNumber()) {
            return new SMINumber(input.getCppPointer());
        }
        throw new StateMachineInputException("Unknown State Machine Input Instance for " + input.getName() + '.');
    }

    private native boolean cppAdvance(long cppPointer, float elapsedTime);

    private native long cppAnimationByIndex(long cppPointer, int index);

    private native long cppAnimationByName(long cppPointer, String name);

    private native int cppAnimationCount(long cppPointer);

    private native String cppAnimationNameByIndex(long cppPointer, int index);

    private native RectF cppBounds(long cppPointer);

    private native void cppDraw(long cppPointer, long rendererPointer);

    private native void cppDrawAligned(long cppPointer, long rendererPointer, Fit fit, Alignment alignment, float scaleFactor);

    private native long cppFindTextValueRun(long cppPointer, String name);

    private native long cppFindTextValueRunAtPath(long cppPointer, String name, String path);

    private native String cppFindValueOfTextValueRun(long cppPointer, String name);

    private native String cppFindValueOfTextValueRunAtPath(long cppPointer, String name, String path);

    private native float cppGetArtboardHeight(long cppPointer);

    private native float cppGetArtboardWidth(long cppPointer);

    private native float cppGetVolume(long cppPointer);

    private native long cppInputByNameAtPath(long cppPointer, String name, String path);

    private native String cppName(long cppPointer);

    private native void cppResetArtboardSize(long cppPointer);

    private native void cppSetArtboardHeight(long cppPointer, float height);

    private native void cppSetArtboardWidth(long cppPointer, float width);

    private native boolean cppSetValueOfTextValueRun(long cppPointer, String name, String newText);

    private native boolean cppSetValueOfTextValueRunAtPath(long cppPointer, String name, String newText, String path);

    private native void cppSetViewModelInstance(long cppPointer, long instancePointer);

    private native void cppSetVolume(long cppPointer, float volume);

    private native long cppStateMachineByIndex(long cppPointer, int index);

    private native long cppStateMachineByName(long cppPointer, String name);

    private native int cppStateMachineCount(long cppPointer);

    private native String cppStateMachineNameByIndex(long cppPointer, int index);

    public static /* synthetic */ void draw$default(Artboard artboard, long j10, Fit fit, Alignment alignment, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: draw");
        }
        if ((i10 & 8) != 0) {
            f10 = 1.0f;
        }
        artboard.draw(j10, fit, alignment, f10);
    }

    public boolean advance(float elapsedTime) {
        boolean zCppAdvance;
        synchronized (this.lock) {
            zCppAdvance = cppAdvance(getCppPointer(), elapsedTime);
        }
        return zCppAdvance;
    }

    public LinearAnimationInstance animation(int index) throws AnimationException {
        long jCppAnimationByIndex = cppAnimationByIndex(getCppPointer(), index);
        if (jCppAnimationByIndex != 0) {
            LinearAnimationInstance linearAnimationInstance = new LinearAnimationInstance(jCppAnimationByIndex, this.lock, 0.0f, 4, null);
            getDependencies().add(linearAnimationInstance);
            return linearAnimationInstance;
        }
        throw new AnimationException("No Animation found at index " + index + '.');
    }

    @Override // app.rive.runtime.kotlin.core.NativeObject
    public native void cppDelete(long pointer);

    public void draw(long rendererAddress) {
        synchronized (this.lock) {
            cppDraw(getCppPointer(), rendererAddress);
            Unit unit = Unit.INSTANCE;
        }
    }

    public int getAnimationCount() {
        return cppAnimationCount(getCppPointer());
    }

    public List<String> getAnimationNames() {
        IntRange intRangeUntil = RangesKt.until(0, getAnimationCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            arrayList.add(cppAnimationNameByIndex(getCppPointer(), ((IntIterator) it2).nextInt()));
        }
        return arrayList;
    }

    public RectF getBounds() {
        return cppBounds(getCppPointer());
    }

    public LinearAnimationInstance getFirstAnimation() throws AnimationException {
        return animation(0);
    }

    public StateMachineInstance getFirstStateMachine() throws StateMachineException {
        return stateMachine(0);
    }

    public float getHeight() {
        return cppGetArtboardHeight(getCppPointer());
    }

    public String getName() {
        return cppName(getCppPointer());
    }

    public int getStateMachineCount() {
        return cppStateMachineCount(getCppPointer());
    }

    public List<String> getStateMachineNames() {
        IntRange intRangeUntil = RangesKt.until(0, getStateMachineCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            arrayList.add(cppStateMachineNameByIndex(getCppPointer(), ((IntIterator) it2).nextInt()));
        }
        return arrayList;
    }

    public String getTextRunValue(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return cppFindValueOfTextValueRun(getCppPointer(), name);
    }

    public ViewModelInstance getViewModelInstance() {
        return this.viewModelInstance;
    }

    public float getVolume() {
        return cppGetVolume(getCppPointer());
    }

    public float getWidth() {
        return cppGetArtboardWidth(getCppPointer());
    }

    public SMIInput input(String name, String path) throws StateMachineInputException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        long jCppInputByNameAtPath = cppInputByNameAtPath(getCppPointer(), name, path);
        if (jCppInputByNameAtPath != 0) {
            return convertInput(new SMIInput(jCppInputByNameAtPath));
        }
        throw new StateMachineInputException("No StateMachineInput found with name \"" + name + "\" in nested artboard " + path + '.');
    }

    public ViewModelInstance receiveViewModelInstance(ViewModelInstance.Transfer transfer) throws ViewModelException {
        Intrinsics.checkNotNullParameter(transfer, "transfer");
        ViewModelInstance viewModelInstanceEnd$kotlin_release = transfer.end$kotlin_release();
        getDependencies().add(viewModelInstanceEnd$kotlin_release);
        setViewModelInstance(viewModelInstanceEnd$kotlin_release);
        return viewModelInstanceEnd$kotlin_release;
    }

    public void resetArtboardSize() {
        cppResetArtboardSize(getCppPointer());
    }

    public void setHeight(float f10) {
        cppSetArtboardHeight(getCppPointer(), f10);
    }

    public void setTextRunValue(String name, String textValue) throws TextValueRunException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        if (cppSetValueOfTextValueRun(getCppPointer(), name, textValue)) {
            return;
        }
        throw new TextValueRunException("Could not set text run. No Rive TextValueRun found with name \"" + name + ".\"");
    }

    public void setViewModelInstance(ViewModelInstance viewModelInstance) {
        if (viewModelInstance != null) {
            cppSetViewModelInstance(getCppPointer(), viewModelInstance.getCppPointer());
            this.viewModelInstance = viewModelInstance;
        }
    }

    public void setVolume$kotlin_release(float f10) {
        cppSetVolume(getCppPointer(), f10);
    }

    public void setWidth(float f10) {
        cppSetArtboardWidth(getCppPointer(), f10);
    }

    public StateMachineInstance stateMachine(int index) throws StateMachineException {
        long jCppStateMachineByIndex = cppStateMachineByIndex(getCppPointer(), index);
        if (jCppStateMachineByIndex != 0) {
            StateMachineInstance stateMachineInstance = new StateMachineInstance(jCppStateMachineByIndex, this.lock);
            getDependencies().add(stateMachineInstance);
            return stateMachineInstance;
        }
        throw new StateMachineException("No StateMachine found at index " + index + '.');
    }

    public RiveTextValueRun textRun(String name) throws TextValueRunException {
        Intrinsics.checkNotNullParameter(name, "name");
        long jCppFindTextValueRun = cppFindTextValueRun(getCppPointer(), name);
        if (jCppFindTextValueRun != 0) {
            RiveTextValueRun riveTextValueRun = new RiveTextValueRun(jCppFindTextValueRun);
            getDependencies().add(riveTextValueRun);
            return riveTextValueRun;
        }
        throw new TextValueRunException("No Rive TextValueRun found with name \"" + name + ".\"");
    }

    public void draw(long rendererAddress, Fit fit, Alignment alignment, float scaleFactor) {
        Intrinsics.checkNotNullParameter(fit, "fit");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        synchronized (this.lock) {
            cppDrawAligned(getCppPointer(), rendererAddress, fit, alignment, scaleFactor);
            Unit unit = Unit.INSTANCE;
        }
    }

    public String getTextRunValue(String name, String path) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        return cppFindValueOfTextValueRunAtPath(getCppPointer(), name, path);
    }

    public void setTextRunValue(String name, String textValue, String path) throws TextValueRunException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        Intrinsics.checkNotNullParameter(path, "path");
        if (cppSetValueOfTextValueRunAtPath(getCppPointer(), name, textValue, path)) {
            return;
        }
        throw new TextValueRunException("Could not set text run value at path. No Rive TextValueRun found with name \"" + name + ".\" in nested artboard \"" + path + ".\"");
    }

    public LinearAnimationInstance animation(String name) throws AnimationException {
        Intrinsics.checkNotNullParameter(name, "name");
        long jCppAnimationByName = cppAnimationByName(getCppPointer(), name);
        if (jCppAnimationByName == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Animation \"");
            sb2.append(name);
            sb2.append("\" not found. Available Animations: ");
            List<String> animationNames = getAnimationNames();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(animationNames, 10));
            Iterator<T> it2 = animationNames.iterator();
            while (it2.hasNext()) {
                arrayList.add(Typography.quote + ((String) it2.next()) + Typography.quote);
            }
            sb2.append(arrayList);
            sb2.append(Typography.quote);
            throw new AnimationException(sb2.toString());
        }
        LinearAnimationInstance linearAnimationInstance = new LinearAnimationInstance(jCppAnimationByName, this.lock, 0.0f, 4, null);
        getDependencies().add(linearAnimationInstance);
        return linearAnimationInstance;
    }

    public StateMachineInstance stateMachine(String name) throws StateMachineException {
        Intrinsics.checkNotNullParameter(name, "name");
        long jCppStateMachineByName = cppStateMachineByName(getCppPointer(), name);
        if (jCppStateMachineByName != 0) {
            StateMachineInstance stateMachineInstance = new StateMachineInstance(jCppStateMachineByName, this.lock);
            getDependencies().add(stateMachineInstance);
            return stateMachineInstance;
        }
        throw new StateMachineException("No StateMachine found with name " + name + '.');
    }

    public RiveTextValueRun textRun(String name, String path) throws TextValueRunException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        long jCppFindTextValueRunAtPath = cppFindTextValueRunAtPath(getCppPointer(), name, path);
        if (jCppFindTextValueRunAtPath != 0) {
            RiveTextValueRun riveTextValueRun = new RiveTextValueRun(jCppFindTextValueRunAtPath);
            getDependencies().add(riveTextValueRun);
            return riveTextValueRun;
        }
        throw new TextValueRunException("No Rive TextValueRun found with name \"" + name + ".\" in nested artboard " + path);
    }
}
