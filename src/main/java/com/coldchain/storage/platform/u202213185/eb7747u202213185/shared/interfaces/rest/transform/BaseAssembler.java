package com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.interfaces.rest.transform;

import java.util.List;

public class BaseAssembler <I, O>{
    O toModel(I input) {
        return null;
    }

    List<O> toModels(List<I> inputs) {
        return inputs.stream().map(this::toModel).toList();
    }

}
