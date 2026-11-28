package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB!\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0002R\u001e\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/DefaultTemplateResolver;", "Lcom/paytm/sprint/sdk/sdui/actions/TemplateResolver;", "jqlResolver", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "resolve", "template", "context", "Lcom/paytm/sprint/sdk/sdui/actions/ActionContext;", "resolveExpression", "expression", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultTemplateResolver implements TemplateResolver {
    public static final int $stable = 0;
    private static final Regex TEMPLATE_PATTERN = new Regex("\\{\\{([^}]+)\\}\\}");
    private final Function1<String, String> jqlResolver;

    public DefaultTemplateResolver() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolve$lambda$0(DefaultTemplateResolver defaultTemplateResolver, ActionContext actionContext, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        String strResolveExpression = defaultTemplateResolver.resolveExpression(StringsKt.trim((CharSequence) matchResult.getGroupValues().get(1)).toString(), actionContext);
        return strResolveExpression != null ? strResolveExpression : matchResult.getValue();
    }

    private final String resolveExpression(String expression, ActionContext context) {
        Object value;
        String string;
        if (Intrinsics.areEqual(expression, "value") || Intrinsics.areEqual(expression, "currentValue")) {
            return context.getCurrentValue();
        }
        if (StringsKt.startsWith$default(expression, "state.", false, 2, (Object) null)) {
            Object value2 = context.getStateProvider().getValue(StringsKt.removePrefix(expression, (CharSequence) "state."));
            if (value2 != null) {
                return value2.toString();
            }
            return null;
        }
        if (StringsKt.startsWith$default(expression, "form.", false, 2, (Object) null)) {
            String strRemovePrefix = StringsKt.removePrefix(expression, (CharSequence) "form.");
            String formId = context.getFormId();
            if (formId == null) {
                formId = "default";
            }
            Object obj = context.getStateProvider().getFormData(formId).get(strRemovePrefix);
            if (obj != null) {
                return obj.toString();
            }
            return null;
        }
        if (StringsKt.startsWith$default(expression, "$", false, 2, (Object) null)) {
            Function1<String, String> function1 = this.jqlResolver;
            if (function1 != null) {
                return function1.invoke(expression);
            }
            return null;
        }
        if (Intrinsics.areEqual(expression, "componentId")) {
            return context.getComponentId();
        }
        if (Intrinsics.areEqual(expression, "formId")) {
            return context.getFormId();
        }
        Object value3 = context.getStateProvider().getValue(expression);
        if (value3 != null && (string = value3.toString()) != null) {
            return string;
        }
        BindsValue bindsValue = context.getBindsValue();
        if (bindsValue == null || (value = bindsValue.getValue(expression)) == null) {
            return null;
        }
        return value.toString();
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.TemplateResolver
    public String resolve(String template, final ActionContext context) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(context, "context");
        return !StringsKt.contains$default((CharSequence) template, (CharSequence) "{{", false, 2, (Object) null) ? template : TEMPLATE_PATTERN.replace(template, new Function1() { // from class: com.paytm.sprint.sdk.sdui.actions.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DefaultTemplateResolver.resolve$lambda$0(this.njNibPNp, context, (MatchResult) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultTemplateResolver(Function1<? super String, String> function1) {
        this.jqlResolver = function1;
    }

    public /* synthetic */ DefaultTemplateResolver(Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function1);
    }
}
