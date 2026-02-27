package com.example.ui.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.CocktailResponseScreenState
import com.example.domain.CocktailResponse
import com.example.domain.FetchInfoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class CocktailViewModel@Inject constructor(private val fetchToDoUseCase: FetchInfoUseCase) : ViewModel() {

    private val _cocktail = MutableLiveData<CocktailResponse>()
    val cocktails: MutableLiveData<CocktailResponse> = _cocktail

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    private val _cocktailResponseScreenState = MutableLiveData<CocktailResponseScreenState>()
    val cocktailResponseScreenState : LiveData<CocktailResponseScreenState> = _cocktailResponseScreenState


    fun fetchCocktails(name: String) {
        _loading.value = true

        viewModelScope.launch {
            when(val response = fetchToDoUseCase(name)) {
                is CocktailResponse.Error -> {
                    _cocktailResponseScreenState.value = CocktailResponseScreenState.Error
                }
                CocktailResponse.Loading -> {
                    _cocktailResponseScreenState.value = CocktailResponseScreenState.Loading
                }
                is CocktailResponse.Success -> {
                        withContext(Dispatchers.Main) {
                            _cocktailResponseScreenState.value = CocktailResponseScreenState.Success(
                                info = response
                            )

                        }

                }
            }
        }

    }



}