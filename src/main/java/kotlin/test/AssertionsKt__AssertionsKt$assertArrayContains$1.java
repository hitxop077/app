package kotlin.test;

import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\t\b\u0000\u0010\u0002¢\u0006\u0002\b\u0003\"\u0004\b\u0001\u0010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", PaymentBankConstants.EXTRA_ALL_SLFD, "Lkotlin/internal/OnlyInputTypes;", "E", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class AssertionsKt__AssertionsKt$assertArrayContains$1 extends Lambda implements Function0<String> {
    final /* synthetic */ A $array;
    final /* synthetic */ Function1<A, String> $contentToString;
    final /* synthetic */ E $element;
    final /* synthetic */ String $message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AssertionsKt__AssertionsKt$assertArrayContains$1(String str, Function1<? super A, String> function1, A a10, E e10) {
        super(0);
        this.$message = str;
        this.$contentToString = function1;
        this.$array = a10;
        this.$element = e10;
    }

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
    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return UtilsKt.messagePrefix(this.$message) + "Expected the array to contain the element.\nArray <" + this.$contentToString.invoke(this.$array) + ">, element <" + this.$element + ">.";
    }
}
