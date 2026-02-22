import org.neuroph.core.NeuralNetwork;
import org.neuroph.core.data.DataSet;
import org.neuroph.core.data.DataSetRow;
/**
 * @author Amirsam Bahador, J2OS (Java2OpenSource) Organization
 * @version 1.0
 * @since 2014-06-20
 */

public class AssociativeMemory extends NeuralNetwork {
    private DataSet dataSet;
    private double[] input;
    private double[] similarities;
    public void learn(DataSet dataSet) {
        this.dataSet = dataSet;
    }
    @Override
    public void setInput(double[] input) {
        this.input = input;
    }
    @Override
    public void calculate() {
        similarities = new double[dataSet.size()];
        int rowNum = 0;
        for (DataSetRow row : dataSet.getRows()) {
            double[] pattern = row.getInput();
            double dot = 0;
            for (int i = 0; i < pattern.length; i++) {
                dot += input[i] * pattern[i];
            }
            similarities[rowNum] = dot;
            rowNum++;
        }
    }
    private int getMaxSimilarityIndex() {
        int maxIndex = 0;
        for (int i = 1; i < similarities.length; i++) {
            if (similarities[i] > similarities[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    @Override
    public double[] getOutput() {
        calculate();
        return dataSet.getRowAt(getMaxSimilarityIndex()).getInput();
    }
}
