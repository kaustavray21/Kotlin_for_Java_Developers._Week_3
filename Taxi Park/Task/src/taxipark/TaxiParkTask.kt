package taxipark

/*
 * Task #1. Find all the drivers who performed no trips.
 */
fun TaxiPark.findFakeDrivers(): Set<Driver> =
    allDrivers.filter { d -> trips.none { it.driver == d } }.toSet()

/*
 * Task #2. Find all the clients who completed at least the given number of trips.
 */
fun TaxiPark.findFaithfulPassengers(minTrips: Int): Set<Passenger> =
    allPassengers
        .filter { p -> trips.count { p in it.passengers } >= minTrips }
        .toSet()

/*
 * Task #3. Find all the passengers, who were taken by a given driver more than once.
 */
fun TaxiPark.findFrequentPassengers(driver: Driver): Set<Passenger> =
    trips
        .filter { it.driver == driver }
        .flatMap(Trip::passengers)
        .groupBy { it }
        .filter { it.value.size > 1 }
        .keys

/*
 * Task #4. Find the passengers who had a discount for majority of their trips.
 */
fun TaxiPark.findSmartPassengers(): Set<Passenger> =
    allPassengers
        .filter { p ->
            val (withDiscount, withoutDiscount) = trips
                .filter { p in it.passengers }
                .partition { it.discount != null && it.discount > 0.0 }
            withDiscount.size > withoutDiscount.size
        }
        .toSet()

/*
 * Task #5. Find the most frequent trip duration among minute periods 0..9, 10..19, 20..29, and so on.
 * Return any period if many are the most frequent, return `null` if there're no trips.
 */
fun TaxiPark.findTheMostFrequentTripDurationPeriod(): IntRange? {
    if (trips.isEmpty()) return null

    val mostFrequentDurationStart = trips
        .map { it.duration }
        .groupBy { it / 10 * 10 }
        .maxByOrNull { (_, durations) -> durations.size }
        ?.key

    return mostFrequentDurationStart?.let { it until it + 10 }
}

/*
 * Task #6.
 * Check whether 20% of the drivers contribute 80% of the income.
 */
fun TaxiPark.checkParetoPrinciple(): Boolean {
    if (trips.isEmpty()) return false

    val totalIncome = trips.sumOf(Trip::cost)
    val incomeByDriver = allDrivers
        .associateWith { driver ->
            trips.filter { it.driver == driver }.sumOf(Trip::cost)
        }
        .toList()
        .sortedByDescending { it.second }

    val numberOfTopDrivers = (allDrivers.size * 0.2).toInt()
    val incomeOfTopDrivers = incomeByDriver
        .take(numberOfTopDrivers)
        .sumOf { it.second }

    return incomeOfTopDrivers >= totalIncome * 0.8
}