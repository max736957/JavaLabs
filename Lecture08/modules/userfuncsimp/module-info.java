module userfuncsimp {
    requires userfuncs;
    provides binaryfuncs.ServiceProvider with
        binaryfuncsimp.AverageProvider, binaryfuncsimp.DifferenceProvider;
}
