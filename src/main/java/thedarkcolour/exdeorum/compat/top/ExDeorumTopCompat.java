package thedarkcolour.exdeorum.compat.top;

import java.util.function.Function;
import mcjty.theoneprobe.api.ITheOneProbe;

public class ExDeorumTopCompat implements Function<ITheOneProbe, Void> {
    public Void apply(ITheOneProbe top) {
        top.registerProvider(new ExDeorumInfoProvider());
        return null;
    }
}
