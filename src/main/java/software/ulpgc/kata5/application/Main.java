package software.ulpgc.kata5.application;

import java.io.IOException;

public class Main {
    static void main() throws IOException {

        Dekstop.
                create(new RemoteStore(MovieDeserializer::fromTsv))
                .display()
                .setVisible(true);
    }


}
