# Review tracker

Open the [editable review table](https://github.com/users/pepperboy123456-beep/projects/1/views/1)
to track fresh practice across 303 problem/exercise groups, including 217 distinct
LeetCode problems. Different implementations of the same problem share one row.
Java examples and utilities are included too.

The GitHub Project is the live source of review progress. This file keeps the
instructions and linked problem directory, not a second copy of statuses or dates.

For adjacent DSA `_Hints.md` learning logs, follow [DSA_SESSION_START.md](DSA_SESSION_START.md):
**never copy complete Java implementations into Markdown**. Link to the `.java`
source and include only concise snippets/diffs needed to explain mistakes.

## How to update

1. Sign in to GitHub as the project owner and open the editable review table.
2. Filter by Topic or find the problem by title.
3. Use its Code link to open the source folder. Open the row's title to see every
   individual implementation link, including revisions and separate attempts.
4. After practicing, edit Status and Last reviewed directly in their cells.
5. Set Next review and add a short note about what you missed or want to remember.

After each completed review, advance Status from Unreviewed to 1-Reviewed,
then 2-Reviewed through 5-Reviewed. Last reviewed records the latest session;
use Notes if you want to keep dates or observations from earlier rounds.

Changes save immediately in the Project; there is no commit or Markdown editing
step. The table is public to read, but editing requires write access. All 869
implementation links are also preserved in the [problem catalog](PROBLEMS.md).

Use the date picker or `YYYY-MM-DD` dates. Leave dates blank until you actually
review a problem. Dates are manual; no automatic reminders have been configured.

Tracking began on 2026-12-20 with every entry Unreviewed. Existing code, imports,
passing tests, and commits do not count as a fresh review.

| Status | Meaning |
| --- | --- |
| Unreviewed | No fresh review recorded since tracking began. |
| 1-Reviewed | Completed the first review and can explain the solution; references may have been used. |
| 2-Reviewed | Completed the second review. |
| 3-Reviewed | Completed the third review. |
| 4-Reviewed | Completed the fourth review. |
| 5-Reviewed | Completed the fifth review. |
| Solved unaided | Implemented and tested the solution without looking at an existing solution. |
| Revisit | Needs another attempt or a clearer understanding. |

## Adding a problem

Add it to the [problem catalog](PROBLEMS.md) and the linked directory below.
In the editable review table, add a draft item, put all its implementation links
in the description, and set Topic, Code, and Status (initially Unreviewed).
Leave dates and notes blank until you practice it. Draft items stay in the
Project; there is no need to create a repository issue for each problem.

The directory below is navigation only. Update review progress in the Project.

## Topics

- [arrays](#arrays) (32 groups)
- [backtracking](#backtracking) (7 groups)
- [binarysearch](#binarysearch) (11 groups)
- [binarytree](#binarytree) (50 groups)
- [bitmanipulation](#bitmanipulation) (11 groups)
- [datastructures](#datastructures) (2 groups)
- [dynamicprogramming](#dynamicprogramming) (36 groups)
- [graphs](#graphs) (16 groups)
- [graphs.topologicalsort](#graphstopologicalsort) (6 groups)
- [heap](#heap) (6 groups)
- [intervals](#intervals) (9 groups)
- [javalanguage.basics](#javalanguagebasics) (3 groups)
- [javalanguage.designpatterns](#javalanguagedesignpatterns) (1 groups)
- [javalanguage.interfaces](#javalanguageinterfaces) (1 groups)
- [javalanguage.iterators](#javalanguageiterators) (6 groups)
- [linkedlist](#linkedlist) (9 groups)
- [math](#math) (16 groups)
- [matrix](#matrix) (15 groups)
- [queue](#queue) (2 groups)
- [recursion](#recursion) (4 groups)
- [slidingwindow](#slidingwindow) (8 groups)
- [sorting](#sorting) (10 groups)
- [stack](#stack) (12 groups)
- [strings](#strings) (24 groups)
- [tools](#tools) (1 groups)
- [tries](#tries) (5 groups)

## arrays

- [alternatenegativeandpositive](src/main/java/arrays/alternatenegativeandpositive/)
- [candy_lc135](src/main/java/arrays/candy_lc135/)
- [containerwithmostwater_lc11](src/main/java/arrays/containerwithmostwater_lc11/)
- [deletefrommiddleofarray](src/main/java/arrays/deletefrommiddleofarray/)
- [droneflightplanner](src/main/java/arrays/droneflightplanner/)
- [findallnumbersdisappearedinanarray_lc448](src/main/java/arrays/findallnumbersdisappearedinanarray_lc448/)
- [findduplicateelement_hitachilogic](src/main/java/arrays/findduplicateelement_hitachilogic/)
- [findthecelebrity_lc277](src/main/java/arrays/findthecelebrity_lc277/)
- [firstmissingpositive_lc41](src/main/java/arrays/firstmissingpositive_lc41/)
- [gasstation_lc134](src/main/java/arrays/gasstation_lc134/)
- [interestingpalindromerangesexpedia](src/main/java/arrays/interestingpalindromerangesexpedia/)
- [jumpgame_lc55](src/main/java/arrays/jumpgame_lc55/)
- [longestconsecutivesequence_lc128](src/main/java/arrays/longestconsecutivesequence_lc128/)
- [majorityelement_lc169](src/main/java/arrays/majorityelement_lc169/)
- [maxconsecutiveones_lc485](src/main/java/arrays/maxconsecutiveones_lc485/)
- [mergesortedarray_lc88](src/main/java/arrays/mergesortedarray_lc88/)
- [mergetwosortedarrays](src/main/java/arrays/mergetwosortedarrays/)
- [missingranges_lc163](src/main/java/arrays/missingranges_lc163/)
- [movezeroes_lc283](src/main/java/arrays/movezeroes_lc283/)
- [plusone_lc66](src/main/java/arrays/plusone_lc66/)
- [productofarrayexceptself_lc238](src/main/java/arrays/productofarrayexceptself_lc238/)
- [removeduplicatesfromsortedarray_lc26](src/main/java/arrays/removeduplicatesfromsortedarray_lc26/)
- [removeelement_lc27](src/main/java/arrays/removeelement_lc27/)
- [shortestunsortedcontinuoussubarray_lc581](src/main/java/arrays/shortestunsortedcontinuoussubarray_lc581/)
- [shuffledeckamazon](src/main/java/arrays/shuffledeckamazon/)
- [subarraysumequalsk_lc560](src/main/java/arrays/subarraysumequalsk_lc560/)
- [threesum_lc15](src/main/java/arrays/threesum_lc15/)
- [threesumclosest_lc16](src/main/java/arrays/threesumclosest_lc16/)
- [threesumsmaller_lc259](src/main/java/arrays/threesumsmaller_lc259/)
- [trappingrainwater_lc42](src/main/java/arrays/trappingrainwater_lc42/)
- [twosum_lc1](src/main/java/arrays/twosum_lc1/)
- [zerosumsubarraysandsubsets](src/main/java/arrays/zerosumsubarraysandsubsets/)

## backtracking

- [binarywatch_lc401](src/main/java/backtracking/binarywatch_lc401/)
- [flipgameii_lc294](src/main/java/backtracking/flipgameii_lc294/)
- [generalizedabbreviation_lc320](src/main/java/backtracking/generalizedabbreviation_lc320/)
- [generateparentheses_lc22](src/main/java/backtracking/generateparentheses_lc22/)
- [nqueens](src/main/java/backtracking/nqueens/)
- [removeinvalidparentheses_lc301](src/main/java/backtracking/removeinvalidparentheses_lc301/)
- [strobogrammaticnumberii_lc247](src/main/java/backtracking/strobogrammaticnumberii_lc247/)

## binarysearch

- [countoccurrenceinsortedarray](src/main/java/binarysearch/countoccurrenceinsortedarray/)
- [findminimuminrotatedsortedarray_lc153](src/main/java/binarysearch/findminimuminrotatedsortedarray_lc153/)
- [findpeakelement_lc162](src/main/java/binarysearch/findpeakelement_lc162/)
- [guessnumberhigherorlower_lc374](src/main/java/binarysearch/guessnumberhigherorlower_lc374/)
- [heaters_lc475](src/main/java/binarysearch/heaters_lc475/)
- [numberjustgreaterthan](src/main/java/binarysearch/numberjustgreaterthan/)
- [searchinrotatedsortedarray_lc33](src/main/java/binarysearch/searchinrotatedsortedarray_lc33/)
- [searchinsertposition_lc35](src/main/java/binarysearch/searchinsertposition_lc35/)
- [smallestgoodbase_lc483](src/main/java/binarysearch/smallestgoodbase_lc483/)
- [sqrt_x_lc69](src/main/java/binarysearch/sqrt_x_lc69/)
- [validperfectsquare_lc367](src/main/java/binarysearch/validperfectsquare_lc367/)

## binarytree

- [binarysearchtreefrominorder](src/main/java/binarytree/binarysearchtreefrominorder/)
- [binarysearchtreefrompostorder](src/main/java/binarytree/binarysearchtreefrompostorder/)
- [binarysearchtreefrompreorder](src/main/java/binarytree/binarysearchtreefrompreorder/)
- [binarytreefrominorderpostorder](src/main/java/binarytree/binarytreefrominorderpostorder/)
- [binarytreefrominorderpreorder](src/main/java/binarytree/binarytreefrominorderpreorder/)
- [binarytreeinordertraversal_lc94](src/main/java/binarytree/binarytreeinordertraversal_lc94/)
- [binarytreelevelordertraversal_lc102](src/main/java/binarytree/binarytreelevelordertraversal_lc102/)
- [binarytreemaximumpathsum_lc124](src/main/java/binarytree/binarytreemaximumpathsum_lc124/)
- [binarytreepaths_lc257](src/main/java/binarytree/binarytreepaths_lc257/)
- [binarytreerevisit](src/main/java/binarytree/binarytreerevisit/)
- [binarytreerightsideview_lc199](src/main/java/binarytree/binarytreerightsideview_lc199/)
- [checkiftwonodesarecousins](src/main/java/binarytree/checkiftwonodesarecousins/)
- [closestbinarysearchtreevalue_lc270](src/main/java/binarytree/closestbinarysearchtreevalue_lc270/)
- [convertsortedlisttobinarysearchtree_lc109](src/main/java/binarytree/convertsortedlisttobinarysearchtree_lc109/)
- [countofsmallernumbersafterself_lc315](src/main/java/binarytree/countofsmallernumbersafterself_lc315/)
- [deepestleftchild](src/main/java/binarytree/deepestleftchild/)
- [diameterofbinarytree](src/main/java/binarytree/diameterofbinarytree/)
- [findbottomlefttreevalue_lc513](src/main/java/binarytree/findbottomlefttreevalue_lc513/)
- [findlargestvalueineachtreerow_lc515](src/main/java/binarytree/findlargestvalueineachtreerow_lc515/)
- [findmodeinbinarysearchtree_lc501](src/main/java/binarytree/findmodeinbinarysearchtree_lc501/)
- [inordersuccessorinbst_lc285](src/main/java/binarytree/inordersuccessorinbst_lc285/)
- [invertbinarytree_lc226](src/main/java/binarytree/invertbinarytree_lc226/)
- [kthsmallestelementinabst_lc230](src/main/java/binarytree/kthsmallestelementinabst_lc230/)
- [largestbstsubtree_lc333](src/main/java/binarytree/largestbstsubtree_lc333/)
- [longestconsecutivesequence_lc298](src/main/java/binarytree/longestconsecutivesequence_lc298/)
- [lowestcommonancestorofabinarysearchtree_lc235](src/main/java/binarytree/lowestcommonancestorofabinarysearchtree_lc235/)
- [lowestcommonancestorofabinarytree_lc236](src/main/java/binarytree/lowestcommonancestorofabinarytree_lc236/)
- [maximumdepthofbinarytree_lc104](src/main/java/binarytree/maximumdepthofbinarytree_lc104/)
- [minimumabsolutedifferenceinbst_lc530](src/main/java/binarytree/minimumabsolutedifferenceinbst_lc530/)
- [minimumdepthofbinarytree_lc111](src/main/java/binarytree/minimumdepthofbinarytree_lc111/)
- [numberclosestto](src/main/java/binarytree/numberclosestto/)
- [numberjustgreaterthankey](src/main/java/binarytree/numberjustgreaterthankey/)
- [populatingnextrightpointersineachnode_lc116](src/main/java/binarytree/populatingnextrightpointersineachnode_lc116/)
- [printallcousinsofanode](src/main/java/binarytree/printallcousinsofanode/)
- [printnodesatkdistancefromroot](src/main/java/binarytree/printnodesatkdistancefromroot/)
- [revisit](src/main/java/binarytree/revisit/)
- [roottoleafequaltosum](src/main/java/binarytree/roottoleafequaltosum/)
- [roottoleafhighestsum](src/main/java/binarytree/roottoleafhighestsum/)
- [sametree_lc100](src/main/java/binarytree/sametree_lc100/)
- [secondlargestelementinbinarysearchtree](src/main/java/binarytree/secondlargestelementinbinarysearchtree/)
- [secondlargestelementinbinarytree](src/main/java/binarytree/secondlargestelementinbinarytree/)
- [serializeanddeserializebinarytree_lc297](src/main/java/binarytree/serializeanddeserializebinarytree_lc297/)
- [subtreeofanothertree_lc572](src/main/java/binarytree/subtreeofanothertree_lc572/)
- [sumofallnodes](src/main/java/binarytree/sumofallnodes/)
- [sumofkelementsinabst](src/main/java/binarytree/sumofkelementsinabst/)
- [sumofleftleaves_lc404](src/main/java/binarytree/sumofleftleaves_lc404/)
- [symmetrictree_lc101](src/main/java/binarytree/symmetrictree_lc101/)
- [treetraversals](src/main/java/binarytree/treetraversals/)
- [uniquebinarysearchtreesii_lc95](src/main/java/binarytree/uniquebinarysearchtreesii_lc95/)
- [validatebinarysearchtree_lc98](src/main/java/binarytree/validatebinarysearchtree_lc98/)

## bitmanipulation

- [checkifallbitsaresetto1](src/main/java/bitmanipulation/checkifallbitsaresetto1/)
- [detectifanumberisapoweroftwo](src/main/java/bitmanipulation/detectifanumberisapoweroftwo/)
- [findthedifference_lc389](src/main/java/bitmanipulation/findthedifference_lc389/)
- [hammingdistance_lc461](src/main/java/bitmanipulation/hammingdistance_lc461/)
- [integerreplacement_lc397](src/main/java/bitmanipulation/integerreplacement_lc397/)
- [maximumproductofwordlengths_lc318](src/main/java/bitmanipulation/maximumproductofwordlengths_lc318/)
- [numberof1bits_lc191](src/main/java/bitmanipulation/numberof1bits_lc191/)
- [repeateddnasequences_lc187](src/main/java/bitmanipulation/repeateddnasequences_lc187/)
- [rightmostsetbitofanumber](src/main/java/bitmanipulation/rightmostsetbitofanumber/)
- [singlenumber_lc136](src/main/java/bitmanipulation/singlenumber_lc136/)
- [totalhammingdistance_lc477](src/main/java/bitmanipulation/totalhammingdistance_lc477/)

## datastructures

- [loggerratelimiter_lc359](src/main/java/datastructures/loggerratelimiter_lc359/)
- [lrucache_lc146](src/main/java/datastructures/lrucache_lc146/)

## dynamicprogramming

- [besttimetobuyandsellstock_lc121](src/main/java/dynamicprogramming/besttimetobuyandsellstock_lc121/)
- [besttimetobuyandsellstockii_lc122](src/main/java/dynamicprogramming/besttimetobuyandsellstockii_lc122/)
- [besttimetobuyandsellstockiii_lc123](src/main/java/dynamicprogramming/besttimetobuyandsellstockiii_lc123/)
- [besttimetobuyandsellstockwithcooldown_lc309](src/main/java/dynamicprogramming/besttimetobuyandsellstockwithcooldown_lc309/)
- [bombenemy_lc361](src/main/java/dynamicprogramming/bombenemy_lc361/)
- [burstballoons_lc312](src/main/java/dynamicprogramming/burstballoons_lc312/)
- [climbingstairs_lc70](src/main/java/dynamicprogramming/climbingstairs_lc70/)
- [coinchange_lc322](src/main/java/dynamicprogramming/coinchange_lc322/)
- [countingbits_lc338](src/main/java/dynamicprogramming/countingbits_lc338/)
- [decodeways_lc91](src/main/java/dynamicprogramming/decodeways_lc91/)
- [editdistance_lc72](src/main/java/dynamicprogramming/editdistance_lc72/)
- [fourkeyskeyboard_lc651](src/main/java/dynamicprogramming/fourkeyskeyboard_lc651/)
- [houserobber_lc198](src/main/java/dynamicprogramming/houserobber_lc198/)
- [houserobberii_lc213](src/main/java/dynamicprogramming/houserobberii_lc213/)
- [houserobberiii_lc337](src/main/java/dynamicprogramming/houserobberiii_lc337/)
- [knapsacktr1](src/main/java/dynamicprogramming/knapsacktr1/)
- [longestcommonsubsequence](src/main/java/dynamicprogramming/longestcommonsubsequence/)
- [longestcommonsubstring](src/main/java/dynamicprogramming/longestcommonsubstring/)
- [longestincreasingsubsequence_lc300](src/main/java/dynamicprogramming/longestincreasingsubsequence_lc300/)
- [longestlineofconsecutiveoneinmatrix_lc562](src/main/java/dynamicprogramming/longestlineofconsecutiveoneinmatrix_lc562/)
- [maximalsquare_lc221](src/main/java/dynamicprogramming/maximalsquare_lc221/)
- [maximumproductsubarray_lc152](src/main/java/dynamicprogramming/maximumproductsubarray_lc152/)
- [maximumsubarray_lc53](src/main/java/dynamicprogramming/maximumsubarray_lc53/)
- [mincostclimbingstairs_lc746](src/main/java/dynamicprogramming/mincostclimbingstairs_lc746/)
- [minimumpathsum_lc64](src/main/java/dynamicprogramming/minimumpathsum_lc64/)
- [paintfence_lc276](src/main/java/dynamicprogramming/paintfence_lc276/)
- [partitionequalsubsetsum_lc416](src/main/java/dynamicprogramming/partitionequalsubsetsum_lc416/)
- [perfectsquares_lc279](src/main/java/dynamicprogramming/perfectsquares_lc279/)
- [russiandollenvelopes_lc354](src/main/java/dynamicprogramming/russiandollenvelopes_lc354/)
- [targetsum_lc494](src/main/java/dynamicprogramming/targetsum_lc494/)
- [templates](src/main/java/dynamicprogramming/templates/)
- [triangle_lc120](src/main/java/dynamicprogramming/triangle_lc120/)
- [uniquebinarysearchtrees_lc96](src/main/java/dynamicprogramming/uniquebinarysearchtrees_lc96/)
- [uniquepaths_lc62](src/main/java/dynamicprogramming/uniquepaths_lc62/)
- [wildcardmatching_lc44](src/main/java/dynamicprogramming/wildcardmatching_lc44/)
- [wordbreak_lc139](src/main/java/dynamicprogramming/wordbreak_lc139/)

## graphs

- [clonegraph_lc133](src/main/java/graphs/clonegraph_lc133/)
- [detectcycle](src/main/java/graphs/detectcycle/)
- [dijkstrasalgorithm](src/main/java/graphs/dijkstrasalgorithm/)
- [disjointset](src/main/java/graphs/disjointset/)
- [findifconnectionexistsatdegree123_ikmock](src/main/java/graphs/findifconnectionexistsatdegree123_ikmock/)
- [friendcircles_lc547](src/main/java/graphs/friendcircles_lc547/)
- [gocapture](src/main/java/graphs/gocapture/)
- [graphtraversals](src/main/java/graphs/graphtraversals/)
- [graphvalidtree_lc261](src/main/java/graphs/graphvalidtree_lc261/)
- [minimumheighttrees_lc310](src/main/java/graphs/minimumheighttrees_lc310/)
- [numberofconnectedcomponentsinanundirectedgraph_lc323](src/main/java/graphs/numberofconnectedcomponentsinanundirectedgraph_lc323/)
- [reconstructitinerary_lc332](src/main/java/graphs/reconstructitinerary_lc332/)
- [representation](src/main/java/graphs/representation/)
- [shortestpathbfs](src/main/java/graphs/shortestpathbfs/)
- [surroundedregions_lc130](src/main/java/graphs/surroundedregions_lc130/)
- [wordladder1letterchange_lc127](src/main/java/graphs/wordladder1letterchange_lc127/)

## graphs.topologicalsort

- [aliendictionary_lc269](src/main/java/graphs/topologicalsort/aliendictionary_lc269/)
- [basics](src/main/java/graphs/topologicalsort/basics/)
- [courseschedule_lc207](src/main/java/graphs/topologicalsort/courseschedule_lc207/)
- [coursescheduleii_lc210](src/main/java/graphs/topologicalsort/coursescheduleii_lc210/)
- [kahnsalgorithm](src/main/java/graphs/topologicalsort/kahnsalgorithm/)
- [sequencereconstruction_lc444](src/main/java/graphs/topologicalsort/sequencereconstruction_lc444/)

## heap

- [basics](src/main/java/heap/basics/)
- [findkpairswithsmallestsums_lc373](src/main/java/heap/findkpairswithsmallestsums_lc373/)
- [findksmallestelementsinastream](src/main/java/heap/findksmallestelementsinastream/)
- [findmedianfromdatastream_lc295](src/main/java/heap/findmedianfromdatastream_lc295/)
- [kthsmallestelementinasortedmatrix_lc378](src/main/java/heap/kthsmallestelementinasortedmatrix_lc378/)
- [mergeksortedlists_lc23](src/main/java/heap/mergeksortedlists_lc23/)

## intervals

- [busiesttimeinthemall](src/main/java/intervals/busiesttimeinthemall/)
- [insertinterval_lc57](src/main/java/intervals/insertinterval_lc57/)
- [maximumconcurrentjobload](src/main/java/intervals/maximumconcurrentjobload/)
- [meetingrooms_lc252](src/main/java/intervals/meetingrooms_lc252/)
- [meetingroomsii_lc253](src/main/java/intervals/meetingroomsii_lc253/)
- [mergeintervals_lc56](src/main/java/intervals/mergeintervals_lc56/)
- [minimumnumberofarrowstoburstballoons_lc452](src/main/java/intervals/minimumnumberofarrowstoburstballoons_lc452/)
- [nonoverlappingintervals_lc435](src/main/java/intervals/nonoverlappingintervals_lc435/)
- [teemoattacking_lc495](src/main/java/intervals/teemoattacking_lc495/)

## javalanguage.basics

- [basics](src/main/java/javalanguage/basics/)
- [enums](src/main/java/javalanguage/basics/enums/)
- [trycatchexceptionfinally](src/main/java/javalanguage/basics/trycatchexceptionfinally/)

## javalanguage.designpatterns

- [singleton](src/main/java/javalanguage/designpatterns/singleton/)

## javalanguage.interfaces

- [example1](src/main/java/javalanguage/interfaces/example1/)

## javalanguage.iterators

- [binarysearchtreeiterator_lc173](src/main/java/javalanguage/iterators/binarysearchtreeiterator_lc173/)
- [flatten2dvector_lc251](src/main/java/javalanguage/iterators/flatten2dvector_lc251/)
- [flattennestedlistiterator_lc341](src/main/java/javalanguage/iterators/flattennestedlistiterator_lc341/)
- [peekingiterator_lc284](src/main/java/javalanguage/iterators/peekingiterator_lc284/)
- [rleiterator](src/main/java/javalanguage/iterators/rleiterator/)
- [zigzagiterator_lc281](src/main/java/javalanguage/iterators/zigzagiterator_lc281/)

## linkedlist

- [copylistwithrandompointer_lc138](src/main/java/linkedlist/copylistwithrandompointer_lc138/)
- [duplicatelistwithrandompointer_ikjohnnyzhou](src/main/java/linkedlist/duplicatelistwithrandompointer_ikjohnnyzhou/)
- [flatteningalinkedlist](src/main/java/linkedlist/flatteningalinkedlist/)
- [flattenlinkedlistwithchildrennode](src/main/java/linkedlist/flattenlinkedlistwithchildrennode/)
- [linkedlistcycle_lc141](src/main/java/linkedlist/linkedlistcycle_lc141/)
- [plusonelinkedlist_lc369](src/main/java/linkedlist/plusonelinkedlist_lc369/)
- [removelinkedlistelements_lc203](src/main/java/linkedlist/removelinkedlistelements_lc203/)
- [removenodesgreaterthan](src/main/java/linkedlist/removenodesgreaterthan/)
- [reversefirstnelementsofalinkedlist](src/main/java/linkedlist/reversefirstnelementsofalinkedlist/)

## math

- [bulbswitcher_lc319](src/main/java/math/bulbswitcher_lc319/)
- [countnumberswithuniquedigits_lc357](src/main/java/math/countnumberswithuniquedigits_lc357/)
- [dividetwointegers_lc29](src/main/java/math/dividetwointegers_lc29/)
- [gcdlcm](src/main/java/math/gcdlcm/)
- [makenumbersmatch](src/main/java/math/makenumbersmatch/)
- [minimummovestoequalarrayelements_lc453](src/main/java/math/minimummovestoequalarrayelements_lc453/)
- [minimummovestoequalarrayelementsii_lc462](src/main/java/math/minimummovestoequalarrayelementsii_lc462/)
- [monotoneincreasingdigits_lc738](src/main/java/math/monotoneincreasingdigits_lc738/)
- [nthdigit_lc400](src/main/java/math/nthdigit_lc400/)
- [numberoftrailingzeroesinfactorial](src/main/java/math/numberoftrailingzeroesinfactorial/)
- [palindromenumber_lc9](src/main/java/math/palindromenumber_lc9/)
- [pow_lc50](src/main/java/math/pow_lc50/)
- [poweroffour_lc342](src/main/java/math/poweroffour_lc342/)
- [powerofthree_lc326](src/main/java/math/powerofthree_lc326/)
- [poweroftwo_lc231](src/main/java/math/poweroftwo_lc231/)
- [sorttransformedarray_lc360](src/main/java/math/sorttransformedarray_lc360/)

## matrix

- [battleshipsinaboard_lc419](src/main/java/matrix/battleshipsinaboard_lc419/)
- [bestmeetingpoint_lc296](src/main/java/matrix/bestmeetingpoint_lc296/)
- [floodfill_lc733](src/main/java/matrix/floodfill_lc733/)
- [gameoflife_lc289](src/main/java/matrix/gameoflife_lc289/)
- [islandperimeter_lc463](src/main/java/matrix/islandperimeter_lc463/)
- [lonelypixeli_lc531](src/main/java/matrix/lonelypixeli_lc531/)
- [numberofcornerrectangles_lc750](src/main/java/matrix/numberofcornerrectangles_lc750/)
- [numberofislands_lc200](src/main/java/matrix/numberofislands_lc200/)
- [pacificatlanticwaterflow_lc417](src/main/java/matrix/pacificatlanticwaterflow_lc417/)
- [setmatrixzeroes_lc73](src/main/java/matrix/setmatrixzeroes_lc73/)
- [shortestdistancefromallbuildings_lc317](src/main/java/matrix/shortestdistancefromallbuildings_lc317/)
- [themaze_lc490](src/main/java/matrix/themaze_lc490/)
- [toeplitzmatrix](src/main/java/matrix/toeplitzmatrix/)
- [wallsandgates_lc286](src/main/java/matrix/wallsandgates_lc286/)
- [zeroonematrix_lc542](src/main/java/matrix/zeroonematrix_lc542/)

## queue

- [averageoflast100numbers](src/main/java/queue/averageoflast100numbers/)
- [designhitcounter_lc362](src/main/java/queue/designhitcounter_lc362/)

## recursion

- [foxgoosebagofbeans](src/main/java/recursion/foxgoosebagofbeans/)
- [outputcontestmatches_lc544](src/main/java/recursion/outputcontestmatches_lc544/)
- [reversefibonacci](src/main/java/recursion/reversefibonacci/)
- [towerofhanoi](src/main/java/recursion/towerofhanoi/)

## slidingwindow

- [longestrepeatingcharacterreplacement_lc424](src/main/java/slidingwindow/longestrepeatingcharacterreplacement_lc424/)
- [longestsubstringwithatmostkdistinctcharacters_lc340](src/main/java/slidingwindow/longestsubstringwithatmostkdistinctcharacters_lc340/)
- [longestsubstringwithatmosttwodistinctcharacters_lc159](src/main/java/slidingwindow/longestsubstringwithatmosttwodistinctcharacters_lc159/)
- [longestsubstringwithoutrepeatingcharacters_lc3](src/main/java/slidingwindow/longestsubstringwithoutrepeatingcharacters_lc3/)
- [minimumwindowsubstring_lc76](src/main/java/slidingwindow/minimumwindowsubstring_lc76/)
- [movingaveragefromdatastream_lc346](src/main/java/slidingwindow/movingaveragefromdatastream_lc346/)
- [slidingwindowmaximum_lc239](src/main/java/slidingwindow/slidingwindowmaximum_lc239/)
- [slidingwindowmedian_lc480](src/main/java/slidingwindow/slidingwindowmedian_lc480/)

## sorting

- [dutchnationalflag](src/main/java/sorting/dutchnationalflag/)
- [kthlargestelementinanarray_lc215](src/main/java/sorting/kthlargestelementinanarray_lc215/)
- [onlyoneswaptosortarray](src/main/java/sorting/onlyoneswaptosortarray/)
- [queuereconstructionbyheight_lc406](src/main/java/sorting/queuereconstructionbyheight_lc406/)
- [quicksort](src/main/java/sorting/quicksort/)
- [relativeranks_lc506](src/main/java/sorting/relativeranks_lc506/)
- [sortingindices](src/main/java/sorting/sortingindices/)
- [validtrianglenumber_lc611](src/main/java/sorting/validtrianglenumber_lc611/)
- [wigglesort_lc280](src/main/java/sorting/wigglesort_lc280/)
- [wigglesortii_lc324](src/main/java/sorting/wigglesortii_lc324/)

## stack

- [basiccalculator_lc224](src/main/java/stack/basiccalculator_lc224/)
- [dailytemperatures_lc739](src/main/java/stack/dailytemperatures_lc739/)
- [decodestring_lc394](src/main/java/stack/decodestring_lc394/)
- [implementqueueusingstacks_lc232](src/main/java/stack/implementqueueusingstacks_lc232/)
- [largestrectangleinhistogram_lc84](src/main/java/stack/largestrectangleinhistogram_lc84/)
- [logsquestionhung](src/main/java/stack/logsquestionhung/)
- [minstack_lc155](src/main/java/stack/minstack_lc155/)
- [nextgreaterelement](src/main/java/stack/nextgreaterelement/)
- [nextgreaterelementii_lc503](src/main/java/stack/nextgreaterelementii_lc503/)
- [removekdigits_lc402](src/main/java/stack/removekdigits_lc402/)
- [sortastack](src/main/java/stack/sortastack/)
- [validparentheses_lc20](src/main/java/stack/validparentheses_lc20/)

## strings

- [addstrings_lc415](src/main/java/strings/addstrings_lc415/)
- [detectcapital_lc520](src/main/java/strings/detectcapital_lc520/)
- [flipgame_lc293](src/main/java/strings/flipgame_lc293/)
- [groupanagrams_lc49](src/main/java/strings/groupanagrams_lc49/)
- [groupshiftedstrings_lc249](src/main/java/strings/groupshiftedstrings_lc249/)
- [licensekeyformatting_lc482](src/main/java/strings/licensekeyformatting_lc482/)
- [longestabsolutefilepath_lc388](src/main/java/strings/longestabsolutefilepath_lc388/)
- [longeststringsininputexpedia](src/main/java/strings/longeststringsininputexpedia/)
- [longestwordindictionarythroughdeleting_lc524](src/main/java/strings/longestwordindictionarythroughdeleting_lc524/)
- [missingwords](src/main/java/strings/missingwords/)
- [multiplystrings_lc43](src/main/java/strings/multiplystrings_lc43/)
- [palindromewithorwithoutspacesorcapitalization](src/main/java/strings/palindromewithorwithoutspacesorcapitalization/)
- [readncharactersgivenread4_lc157](src/main/java/strings/readncharactersgivenread4_lc157/)
- [reversevowelsofastring_lc345](src/main/java/strings/reversevowelsofastring_lc345/)
- [runlengthencodingexpedia](src/main/java/strings/runlengthencodingexpedia/)
- [sentencescreenfitting_lc418](src/main/java/strings/sentencescreenfitting_lc418/)
- [shortestcompletingword_lc748](src/main/java/strings/shortestcompletingword_lc748/)
- [sortcharactersbyfrequency_lc451](src/main/java/strings/sortcharactersbyfrequency_lc451/)
- [spelloutnumber](src/main/java/strings/spelloutnumber/)
- [strobogrammaticnumber_lc246](src/main/java/strings/strobogrammaticnumber_lc246/)
- [studentattendancerecordi_lc551](src/main/java/strings/studentattendancerecordi_lc551/)
- [validanagram_lc242](src/main/java/strings/validanagram_lc242/)
- [validwordabbreviation_lc408](src/main/java/strings/validwordabbreviation_lc408/)
- [validwordsquare_lc422](src/main/java/strings/validwordsquare_lc422/)

## tools

- [leetcodeformatter](src/main/java/tools/leetcodeformatter/)

## tries

- [addandsearchworddatastructuredesign_lc211](src/main/java/tries/addandsearchworddatastructuredesign_lc211/)
- [designsearchautocompletesystem_lc642](src/main/java/tries/designsearchautocompletesystem_lc642/)
- [findwordsanditssubstringsindictionary_ikmock3](src/main/java/tries/findwordsanditssubstringsindictionary_ikmock3/)
- [implementtrieprefixtree_lc208](src/main/java/tries/implementtrieprefixtree_lc208/)
- [wordsquares_lc425](src/main/java/tries/wordsquares_lc425/)
