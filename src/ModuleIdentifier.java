import java.util.HashSet;
import java.util.Set;

class ModuleIdentifier {
    private Set<String> moduleIdentifiers = new HashSet<>();

    public boolean isModuleIdentifierInUse(String moduleIdentifier) {
        return moduleIdentifiers.contains(moduleIdentifier);
    }

    public void addModuleIdentifier(String moduleIdentifier) {
        moduleIdentifiers.add(moduleIdentifier);
    }
}
