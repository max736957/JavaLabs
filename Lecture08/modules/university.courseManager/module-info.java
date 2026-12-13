module university.courseManager {
    requires transitive university.databaseModule;
    requires static university.dataManager;
    exports university.courses to university.studentManager;
}
