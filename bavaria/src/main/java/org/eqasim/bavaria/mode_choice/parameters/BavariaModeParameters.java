package org.eqasim.bavaria.mode_choice.parameters;

import org.eqasim.core.simulation.mode_choice.parameters.ModeParameters;

public class BavariaModeParameters extends ModeParameters {
	public class BavariaCarPassengerParameters {
		public double alpha_u;
		public double betaInVehicleTravelTime_u_min;
		public double betaDrivingPermit_u;
	}

	public final BavariaCarPassengerParameters carPassenger = new BavariaCarPassengerParameters();

	public class BavariaPtParameters {
		public double betaDrivingPermit_u;
		public double onlyBus_u;
	}

	public final BavariaPtParameters bavariaPt = new BavariaPtParameters();

	public class BavariaDrtParameters {
		// added to each DRT leg that is part of a feeder trip (not to standalone DRT)
		public double feederBonus_u;
	}

	public final BavariaDrtParameters bavariaDrt = new BavariaDrtParameters();

	public double betaAccessTime_u_min;

	public static BavariaModeParameters buildDefault() {
		BavariaModeParameters parameters = new BavariaModeParameters();

		// Access
		parameters.betaAccessTime_u_min = -0.031239;

		// Cost
		parameters.betaCost_u_MU = -0.310998;
		parameters.lambdaCostEuclideanDistance = -0.257501;
		parameters.referenceEuclideanDistance_km = 4.4;

		// Car
		parameters.car.alpha_u = 0.8; // -0.201465; // 0.4
		parameters.car.betaTravelTime_u_min = -0.042431;

		// Car passenger
		parameters.carPassenger.alpha_u = -1.6; // -1.713201;  // -1.4
		parameters.carPassenger.betaDrivingPermit_u = -0.835542;
		parameters.carPassenger.betaInVehicleTravelTime_u_min = -0.069976;

		// PT
		parameters.pt.alpha_u = 2.15;  // was 1.2
		parameters.pt.betaLineSwitch_u = -0.417658;
		parameters.pt.betaInVehicleTime_u_min = -0.025;  // was -0.015501
		parameters.pt.betaWaitingTime_u_min = -0.011;     // was -0.011801 // was -0.03

		parameters.bavariaPt.betaDrivingPermit_u = -0.531426;
		parameters.bavariaPt.onlyBus_u = -1.9;    // was -1.416309;

		// Bike
		parameters.bike.alpha_u = -2.2; // -2.927596; -0.5
		parameters.bike.betaTravelTime_u_min = -0.093485;

		// Walk
		parameters.walk.alpha_u = 1.2; // 1.685152;
		parameters.walk.betaTravelTime_u_min = -0.162285;

		// DRT
		parameters.drt.alpha_u = 0.25;
		parameters.drt.betaTravelTime_u_min = -0.15;
		parameters.drt.betaWaitingTime_u_min = -0.15;
		parameters.drt.betaAccessEgressTime_u_min = 0;

		// Feeder DRT
		parameters.bavariaDrt.feederBonus_u = 2.23;
		return parameters;
	}
}
