package at.htlleonding;

import at.htlleonding.Day01.DustyShed;
import at.htlleonding.Day01.DustyShedProcessor;
import at.htlleonding.Day02.FulminatingFarmland;
import at.htlleonding.Day02.FulminatingFarmlandProcessor;
import at.htlleonding.Day03.FoggyForest;
import at.htlleonding.Day03.FoggyForestProcessor;
import at.htlleonding.Day04.PerilousPier;
import at.htlleonding.Day04.PerilousPierProcessor;
import at.htlleonding.Day05.RhythmicFactory;
import at.htlleonding.Day05.RhythmicFactoryProcessor;
import at.htlleonding.Day06.ObscuredAirfield;
import at.htlleonding.Day06.ObscuredAirfieldProcessor;
import at.htlleonding.Day07.LavaFlows;
import at.htlleonding.Day07.LavaFlowsProcessor;

import java.util.List;

public class Main {
	private static final List<BaseClass> mBaseClasses = List.of(
		new DustyShed(new DustyShedProcessor()),
		new FulminatingFarmland(new FulminatingFarmlandProcessor()),
		new FoggyForest(new FoggyForestProcessor()),
		new PerilousPier(new PerilousPierProcessor()),
		new RhythmicFactory(new RhythmicFactoryProcessor()),
		new ObscuredAirfield(new ObscuredAirfieldProcessor()),
		new LavaFlows(new LavaFlowsProcessor())
	);

	//needed for exec plugin to work
	@SuppressWarnings({"UnnecessaryModifier", "unused"})
	public static void main(String[] args) {
		BaseClass latestDay = mBaseClasses.getLast();

		System.out.println();

		latestDay.run();

		//latestDay.runTest(1);
		//latestDay.runTest(2);

		System.out.println();

		//latestDay.runAny(1, Path.of("Day01/Part01/input.txt"));
		//latestDay.runAny(2, Path.of("Day01/Part02/input.txt"));

		System.out.println();
	}
}
