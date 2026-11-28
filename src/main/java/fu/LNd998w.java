package fu;

import kotlin.jvm.internal.Intrinsics;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements RFQ3AA8 {
    public final Node eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd {
        public final int eszJ2B0a;

        public MY3jR() {
            this.eszJ2B0a = LNd998w.this.oZ7qYn().getChildNodes().getLength();
        }

        @Override // fu.N1vNRFSd
        public RFQ3AA8 eszJ2B0a(int i10) {
            Node nodeItem = LNd998w.this.oZ7qYn().getChildNodes().item(i10);
            if (nodeItem instanceof Element) {
                return new AAnYcst((Element) nodeItem);
            }
            Intrinsics.checkNotNull(nodeItem);
            return new LNd998w(nodeItem);
        }

        @Override // fu.N1vNRFSd
        public int getLength() {
            return this.eszJ2B0a;
        }
    }

    public LNd998w(Node n10) {
        Intrinsics.checkNotNullParameter(n10, "n");
        this.eszJ2B0a = n10;
    }

    @Override // fu.RFQ3AA8
    public String aXYSYCVY() {
        String nodeName = this.eszJ2B0a.getNodeName();
        Intrinsics.checkNotNullExpressionValue(nodeName, "getNodeName(...)");
        return nodeName;
    }

    @Override // fu.RFQ3AA8
    public N1vNRFSd dUI84() {
        return new MY3jR();
    }

    @Override // fu.RFQ3AA8
    public String ivfTYNl() {
        String namespaceURI = this.eszJ2B0a.getNamespaceURI();
        Intrinsics.checkNotNullExpressionValue(namespaceURI, "getNamespaceURI(...)");
        return namespaceURI;
    }

    public final Node oZ7qYn() {
        return this.eszJ2B0a;
    }

    @Override // fu.RFQ3AA8
    public String osx7Pl0E() {
        String localName = this.eszJ2B0a.getLocalName();
        Intrinsics.checkNotNullExpressionValue(localName, "getLocalName(...)");
        return localName;
    }

    @Override // fu.RFQ3AA8
    public String zDWsfFRp(String namespaceURI) {
        Intrinsics.checkNotNullParameter(namespaceURI, "namespaceURI");
        String strLookupPrefix = this.eszJ2B0a.lookupPrefix(namespaceURI);
        Intrinsics.checkNotNullExpressionValue(strLookupPrefix, "lookupPrefix(...)");
        return strLookupPrefix;
    }
}
