package fu;

import kotlin.jvm.internal.Intrinsics;
import org.w3c.dom.Element;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends LNd998w implements MY3jR {
    public final Element aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(Element element) {
        super(element);
        Intrinsics.checkNotNullParameter(element, "element");
        this.aXYSYCVY = element;
    }

    @Override // fu.MY3jR
    public String eLbhX59K(String nameSpaceURI, String localName) {
        Intrinsics.checkNotNullParameter(nameSpaceURI, "nameSpaceURI");
        Intrinsics.checkNotNullParameter(localName, "localName");
        String attributeNS = this.aXYSYCVY.getAttributeNS(nameSpaceURI, localName);
        Intrinsics.checkNotNullExpressionValue(attributeNS, "getAttributeNS(...)");
        return attributeNS;
    }

    @Override // fu.MY3jR
    public String eszJ2B0a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String attribute = this.aXYSYCVY.getAttribute(name);
        Intrinsics.checkNotNullExpressionValue(attribute, "getAttribute(...)");
        return attribute;
    }
}
